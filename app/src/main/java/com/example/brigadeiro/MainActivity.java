package com.example.brigadeiro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etUsuario;
    EditText etContrasenia;
    Button btnInicioSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsuario = findViewById(R.id.etUsuario);
        etContrasenia = findViewById(R.id.etContrasenia);
        btnInicioSesion = findViewById(R.id.btnInicioSesion);

        btnInicioSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String usuario = etUsuario.getText().toString().trim();
                String clave = etContrasenia.getText().toString().trim();

                String usuarioValido = "allisonservano";
                String claveValida = "allisonservano123";

                if(usuario.isEmpty() || clave.isEmpty()){

                    Toast.makeText(MainActivity.this,
                            "Complete los campos",
                            Toast.LENGTH_SHORT).show();

                }
                else if(usuario.equals(usuarioValido) && clave.equals(claveValida)){

                    Toast.makeText(MainActivity.this,
                            "Bienvenido nuevamente",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, Registro.class);
                    intent.putExtra("usuario", usuario);
                    startActivity(intent);

                }
                else{

                    Toast.makeText(MainActivity.this,
                            "Usuario o contraseña incorrectos",
                            Toast.LENGTH_SHORT).show();

                }


            }
        });

    }
}