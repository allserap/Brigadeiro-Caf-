package com.example.brigadeiro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Informacion extends AppCompatActivity {

    TextView etNombreR, etRubroR, etNombreC, etUsuario;
    Button btnMenu, btnRegresar, btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_informacion);

        etNombreR = findViewById(R.id.etNombreR);
        etRubroR = findViewById(R.id.etRubroR);
        etNombreC = findViewById(R.id.etNombreC);
        etUsuario = findViewById(R.id.etUsuario);
        btnMenu = findViewById(R.id.btnMenu);
        btnRegresar = findViewById(R.id.btnRegresar);
        btnSalir = findViewById(R.id.btnSalir);

        //recibir datos
        Bundle bundle = getIntent().getExtras();

        String restaurante = bundle.getString("restaurante");
        String rubro = bundle.getString("rubro");
        String cliente = bundle.getString("cliente");
        String usuario = bundle.getString("usuario");

        //mostrar datos
        etNombreR.setText("Restaurante: " + restaurante);
        etRubroR.setText("Rubro: " + rubro);
        etNombreC.setText("Cliente: " + cliente);
        etUsuario.setText("Usuario: " + usuario);

        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Informacion.this, Menu.class);
                intent.putExtra("restaurante", restaurante);
                startActivity(intent);
            }
        });

        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent regresar = new Intent(Informacion.this, Registro.class);
                startActivity(regresar);
            }
        });

        btnSalir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_MAIN);
                intent.addCategory(intent.CATEGORY_HOME);
                intent.setFlags(intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }
        });


    }
}