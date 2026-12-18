package com.example.menu_contextual;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MaterialToolbar toolbar = findViewById(R.id.barra);
        setSupportActionBar(toolbar);
        TextView etiqueta = findViewById(R.id.texto);
        registerForContextMenu(etiqueta);
    }

    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo){
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.options_menu, menu);
    }

    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    public boolean onContextItemSelected(MenuItem item){
        int id = item.getItemId();
        if(id == R.id.ajustes){
            Toast.makeText(this, "Ajustes", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ayuda) {
            Toast.makeText(this, "Ayuda", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.salir) {
            Toast.makeText(this, "Salir", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.informacion) {
            Toast.makeText(this, "Informacion", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.acerca) {
            Toast.makeText(this, "Acerca de", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item){
        int id = item.getItemId();
        if(id == R.id.ajustes){
            Toast.makeText(this, "Ajustes", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ayuda) {
            Toast.makeText(this, "Ayuda", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.salir) {
            Toast.makeText(this, "Salir", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.informacion) {
            Toast.makeText(this, "Informacion", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.acerca) {
            Toast.makeText(this, "Acerca de", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}