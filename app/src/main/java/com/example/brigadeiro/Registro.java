package com.example.brigadeiro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Registro extends AppCompatActivity {

    EditText etNombreR, etRubroRe, etNombreCl;
    Button btnContinuar;
    String usuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro);

        etNombreR = findViewById(R.id.etNombreR);
        etRubroRe = findViewById(R.id.etRubroRe);
        etNombreCl = findViewById(R.id.etNombreCl);
        btnContinuar = findViewById(R.id.btnContinuar);

        usuario = getIntent().getStringExtra("usuario");

        btnContinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String restaurante = etNombreR.getText().toString().trim();
                String rubro = etRubroRe.getText().toString().trim();
                String cliente = etNombreCl.getText().toString().trim();

                if(restaurante.isEmpty() || rubro.isEmpty() || cliente.isEmpty()){
                    Toast.makeText(Registro.this,
                            "Complete todos los campos",
                            Toast.LENGTH_SHORT).show();
                }else{
                    Intent intent = new Intent(Registro.this, Informacion.class);

                    intent.putExtra("restaurante", restaurante);
                    intent.putExtra("rubro", rubro);
                    intent.putExtra("cliente", cliente);
                    intent.putExtra("usuario", usuario);

                    startActivity(intent);
                }
            }
        });

    }
}