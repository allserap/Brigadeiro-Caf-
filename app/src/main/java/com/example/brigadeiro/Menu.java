package com.example.brigadeiro;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Menu extends AppCompatActivity {

    ListView lvMenu;

    String[] platillos = {
            "Pastel de Zanahoria",
            "Cheescake",
            "Pie de Manzana",
            "Pastel de Chocolate",
            "Latte",
            "Frapuccino",
            "Americano",
            "Capuccino"
    };

    String restaurante;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);

        lvMenu = findViewById(R.id.lvMenu);

        // Recibir nombre del restaurante
        restaurante = getIntent().getStringExtra("restaurante");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                platillos
        );

        lvMenu.setAdapter(adapter);

        lvMenu.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                String platilloSeleccionado = platillos[position];

                Toast.makeText(
                        Menu.this,
                        "Seleccionaste " + platilloSeleccionado + " – " + restaurante,
                        Toast.LENGTH_LONG
                ).show();
            }
        });


    }
}