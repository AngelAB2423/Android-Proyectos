package com.example.objetosbasicos;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    int contador = 0;
    TextView textoB;
    String[] nombres = {"Gorda", "miku", "shinshan"};
    String[] letra = {
            "Si el ya no te responde",
            "cuando lo llamas",
            "Y estas necesitando",
            "un hombre",
            "Aquí estoy yo",
            "tu solo dime cuando y donde",
            "(donde)",
            "Que yo le llego",
            "dime cuando y donde",
            "(donde)",
            "Que yo le llego"};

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

        AutoCompleteTextView textoA = findViewById(R.id.autoCompleteTextView);

        ArrayAdapter<String> adaptador = new ArrayAdapter<String>(this, android.R.layout.simple_dropdown_item_1line, nombres);

        textoA.setAdapter(adaptador);

        Button boton = findViewById(R.id.boton);
        Button boton2 = findViewById(R.id.boton2);


        boton.setOnClickListener(this);


        boton2.setOnClickListener(this);

        ToggleButton toggle = findViewById(R.id.toggle);

        textoB = findViewById(R.id.textoB);

        Spinner spinner = findViewById(R.id.spinner);

        String[] peliculas = {"Seleccione una Pelicula","Star Wars", "El Hobbit", "Pesadilla en Elm Street", "Infierno Verda"};

        ArrayAdapter<String> peliculasA = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, peliculas);

        spinner.setAdapter(peliculasA);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                System.out.println("Has seleccionado la pelicula: " + parent.getItemAtPosition(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                System.out.println("No has seleccionado nada");
            }
        });


        RadioGroup grupo = findViewById(R.id.radioG);

        ProgressBar circulo = findViewById(R.id.circulo);

        Switch switch1 = findViewById(R.id.switch1);

        TextView textoSwitch = findViewById(R.id.encendidoApagado);

        switch1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(switch1.isChecked()){
                    textoSwitch.setText("Encendido");
                }else{
                    textoSwitch.setText("Apagado");
                }
            }
        });

        SeekBar barra = findViewById(R.id.barra);

        barra.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                textoB.setText("Volumen " + seekBar.getProgress());
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

    }

    protected void onStart(){
        super.onStart();

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
            if(id == R.id.boton){
                if(contador == letra.length){
                    textoB.setText("");
                    contador = 0;
                }else {
                    textoB.setText(letra[contador]);
                    contador++;
                }
            }else if(id == R.id.boton2){
                textoB.setText("");
                contador = 0;
            }
    }
}