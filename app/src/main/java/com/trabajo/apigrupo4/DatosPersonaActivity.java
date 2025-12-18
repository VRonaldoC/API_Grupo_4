package com.trabajo.apigrupo4;


import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DatosPersonaActivity extends AppCompatActivity {

    private TextView tvnombres;
    private TextView tvapellidos;
    private TextView tvdni;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_datos_persona);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvnombres=(TextView)findViewById(R.id.tvnombres);
        tvapellidos=(TextView)findViewById(R.id.tvapellidos);
        tvdni=(TextView)findViewById(R.id.tvdni);

        String nombres = getIntent().getStringExtra("nombres");
        String apellidoPaterno = getIntent().getStringExtra("apellido_paterno");
        String apellidoMaterno = getIntent().getStringExtra("apellido_materno");
        String dni= getIntent().getStringExtra("dni");

        tvnombres.setText(nombres);
        tvapellidos.setText(apellidoPaterno+ " "+apellidoMaterno);
        tvdni.setText(dni);
    }

    public void regresar(View view){
        finish();
    }
}