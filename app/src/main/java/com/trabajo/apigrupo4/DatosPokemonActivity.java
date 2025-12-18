package com.trabajo.apigrupo4;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DatosPokemonActivity extends AppCompatActivity {

    private TextView tvNombrePokemon, tvPesoPokemon, tvAlturaPokemon, tvHabilidades, tvEstadisticas;
    private ImageView imgPokemon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_datos_pokemon);

        tvNombrePokemon = findViewById(R.id.tvNombrePokemon);
        tvPesoPokemon = findViewById(R.id.tvPesoPokemon);
        tvAlturaPokemon = findViewById(R.id.tvAlturaPokemon);
        tvHabilidades = findViewById(R.id.tvHabilidades);
        tvEstadisticas = findViewById(R.id.tvEstadisticas);
        imgPokemon = findViewById(R.id.imgPokemon);

        String nombre = getIntent().getStringExtra("nombrepokemon");
        int peso = getIntent().getIntExtra("pesopokemon", 0);
        int altura = getIntent().getIntExtra("alturapokemon", 0);

        String imagen = getIntent().getStringExtra("imagen");
        String habilidades = getIntent().getStringExtra("habilidades");
        String estadisticas = getIntent().getStringExtra("estadisticas");

        tvNombrePokemon.setText(nombre);
        tvPesoPokemon.setText(String.valueOf(peso));
        tvAlturaPokemon.setText(String.valueOf(altura));
        tvHabilidades.setText(habilidades);
        tvEstadisticas.setText(estadisticas);

        Glide.with(this).load(imagen).into(imgPokemon);
    }

    public void regresar(View view){
        finish();
    }
}
