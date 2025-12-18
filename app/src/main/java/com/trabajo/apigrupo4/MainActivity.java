package com.trabajo.apigrupo4;

import android.content.Intent; //abrir actividades
import android.os.StrictMode; //llamadas de red
import android.widget.Toast; //mensajes flotantes
import androidx.activity.EdgeToEdge; //muestra de contenido de forma correcta

import org.json.JSONArray;
import org.json.JSONObject; //permite crear y leer objetos json-> apiperu
import java.io.IOException; //errores entrada/salida

import okhttp3.MediaType; //representa contenido de la solicitud http
import okhttp3.OkHttpClient; //solicitudes de red get o post hacia la api
import okhttp3.Request; //la solicitud que envia al servidor
import okhttp3.RequestBody; //cuerpo de la salida
import okhttp3.Response; //respuesta del servidor

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText et1;
    private RadioButton rb1; //dni
    private RadioButton rb2; //pokemon
    private static final String TOKEN = "032616f142fdbcb08f9088cc7027bab9cdd007e96e631bcadf7397ca7cbc8d66";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        et1=(EditText)findViewById(R.id.et1);
        rb1=(RadioButton)findViewById(R.id.rb1);
        rb2=(RadioButton)findViewById(R.id.rb2);

        // Permitir llamadas HTTP en el hilo principal (solo para pruebas)
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public  void buscar(View view){
        String texto = et1.getText().toString().trim();
        if(texto.isEmpty()){
            Toast.makeText(this,"Ingrese un valor", Toast.LENGTH_LONG).show();
            return;
        }
        if(rb1.isChecked()){
            buscardni(texto);
        }else if(rb2.isChecked()){
            buscarpokemon();
        }else{
            Toast.makeText(this,"Seleccione DNI o Pokemon",Toast.LENGTH_SHORT).show();
        }
    }
    private void buscardni(String dni) {
        OkHttpClient client = new OkHttpClient();
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");
        String jsonBody = "{\"dni\":\"" + dni + "\"}";
        RequestBody body = RequestBody.create(jsonBody, JSON);

        Request request = new Request.Builder()
                .url("https://apiperu.dev/api/dni")
                .post(body)
                .addHeader("Accept", "application/json")
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", "Bearer " + TOKEN)
                .build();

        try {
            Response response = client.newCall(request).execute();
            if (!response.isSuccessful()) {
                Toast.makeText(this, "Error al conectar con servidor: " + response.code(), Toast.LENGTH_LONG).show();
                return;
            }

            String responseData = response.body().string();
            JSONObject json = new JSONObject(responseData);

            boolean success = json.getBoolean("success");
            if (!success) {
                Toast.makeText(this, "DNI no encontrado o inválido", Toast.LENGTH_SHORT).show();
                return;
            }

            JSONObject data = json.getJSONObject("data");
            String numero = data.getString("numero");
            String nombres = data.getString("nombres");
            String apePat = data.getString("apellido_paterno");
            String apeMat = data.getString("apellido_materno");

            Intent intent = new Intent(MainActivity.this, DatosPersonaActivity.class);
            intent.putExtra("nombres", nombres);
            intent.putExtra("apellido_paterno", apePat);
            intent.putExtra("apellido_materno", apeMat);
            intent.putExtra("dni", numero);
            startActivity(intent);

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error de conexión: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al procesar los datos", Toast.LENGTH_LONG).show();
        }
    }
    public void buscarpokemon(){
        String nombrePokemon = et1.getText().toString().toLowerCase().trim();

        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url("https://pokeapi.co/api/v2/pokemon/" + nombrePokemon)
                .build();

        try {
            Response response = client.newCall(request).execute();

            if (!response.isSuccessful()){
                Toast.makeText(this,"Pokémon no encontrado",Toast.LENGTH_SHORT).show();
                return;
            }

            String responseData = response.body().string();
            JSONObject json = new JSONObject(responseData);

            String nombre = json.getString("name");
            int peso = json.getInt("weight");
            int altura = json.getInt("height");

            // ABILIDADES
            JSONArray abilities = json.getJSONArray("abilities");
            StringBuilder habilidadesTexto = new StringBuilder();
            for (int i = 0; i < abilities.length(); i++) {
                JSONObject abilityObj = abilities.getJSONObject(i).getJSONObject("ability");
                String habilidad = abilityObj.getString("name");
                habilidadesTexto.append("- ").append(habilidad).append("\n");
            }

            // ESTADÍSTICAS
            JSONArray stats = json.getJSONArray("stats");
            StringBuilder statsTexto = new StringBuilder();
            for (int i = 0; i < stats.length(); i++) {
                JSONObject statObj = stats.getJSONObject(i);
                String nombreStat = statObj.getJSONObject("stat").getString("name");
                int base = statObj.getInt("base_stat");
                statsTexto.append(nombreStat).append(": ").append(base).append("\n");
            }

            // IMAGEN
            String imagen = json.getJSONObject("sprites").getString("front_default");

            Intent intent = new Intent(MainActivity.this, DatosPokemonActivity.class);
            intent.putExtra("nombrepokemon", nombre);
            intent.putExtra("pesopokemon", peso);
            intent.putExtra("alturapokemon", altura);
            intent.putExtra("habilidades", habilidadesTexto.toString());
            intent.putExtra("estadisticas", statsTexto.toString());
            intent.putExtra("imagen", imagen);

            startActivity(intent);

        } catch (Exception e){
            e.printStackTrace();
            Toast.makeText(this,"Error en la API",Toast.LENGTH_LONG).show();
        }
    }

}