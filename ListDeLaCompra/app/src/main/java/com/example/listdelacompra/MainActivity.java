package com.example.listdelacompra;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Spinner spinnerImagenes;
    private EditText etNombre, etCantidad;
    private Button btnAnadir;
    private ListView listViewCompra;

    private List<Item> listaCompra;
    private ShoppingListAdapter shoppingAdapter;

    private List<Item> listaCategorias;
    private SpinnerImageAdapter spinnerAdapter;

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

        spinnerImagenes = findViewById(R.id.spinnerImagenes);
        etNombre = findViewById(R.id.etNombre);
        etCantidad = findViewById(R.id.etCantidad);
        btnAnadir = findViewById(R.id.btnAnadir);
        listViewCompra = findViewById(R.id.listViewCompra);

        listaCategorias = new ArrayList<>();
        listaCategorias.add(new Item(getString(R.string.cat_general), 0, R.drawable.ic_general));
        listaCategorias.add(new Item(getString(R.string.cat_fruta), 0, R.drawable.ic_fruta));
        listaCategorias.add(new Item(getString(R.string.cat_lacteos), 0, R.drawable.ic_lacteos));
        listaCategorias.add(new Item(getString(R.string.cat_panaderia), 0, R.drawable.ic_panaderia));

        spinnerAdapter = new SpinnerImageAdapter(this, listaCategorias);
        spinnerImagenes.setAdapter(spinnerAdapter);

        listaCompra = new ArrayList<>();
        shoppingAdapter = new ShoppingListAdapter(this, listaCompra);
        listViewCompra.setAdapter(shoppingAdapter);

        registerForContextMenu(listViewCompra);

        btnAnadir.setOnClickListener(v -> anadirArticulo());
    }

    private void anadirArticulo() {
        String nombre = etNombre.getText().toString().trim();
        String cantidadStr = etCantidad.getText().toString().trim();

        if (nombre.isEmpty() || cantidadStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_campos), Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int cantidad = Integer.parseInt(cantidadStr);
            Item categoriaSeleccionada = (Item) spinnerImagenes.getSelectedItem();
            int imagenSeleccionada = categoriaSeleccionada.getImagen();

            listaCompra.add(new Item(nombre, cantidad, imagenSeleccionada));
            shoppingAdapter.notifyDataSetChanged();

            etNombre.setText("");
            etCantidad.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.error_campos), Toast.LENGTH_SHORT).show();
        }
    }

    private void mostrarDialogoAnadir() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.menu_anadir));

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 24, 48, 0);

        final EditText inputNombre = new EditText(this);
        inputNombre.setHint(getString(R.string.hint_nombre));
        layout.addView(inputNombre);

        final EditText inputCantidad = new EditText(this);
        inputCantidad.setHint(getString(R.string.hint_cantidad));
        inputCantidad.setInputType(InputType.TYPE_CLASS_NUMBER);
        layout.addView(inputCantidad);

        builder.setView(layout);

        builder.setPositiveButton(getString(R.string.btn_anadir), (dialog, which) -> {
            String nombre = inputNombre.getText().toString().trim();
            String cantidadStr = inputCantidad.getText().toString().trim();
            if (!nombre.isEmpty() && !cantidadStr.isEmpty()) {
                try {
                    int cantidad = Integer.parseInt(cantidadStr);
                    Item categoriaSeleccionada = (Item) spinnerImagenes.getSelectedItem();
                    listaCompra.add(new Item(nombre, cantidad, categoriaSeleccionada.getImagen()));
                    shoppingAdapter.notifyDataSetChanged();
                } catch (NumberFormatException ignored) {
                }
            } else {
                Toast.makeText(this, getString(R.string.error_campos), Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton(android.R.string.cancel, (dialog, which) -> dialog.cancel());
        builder.show();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.listViewCompra) {
            menu.add(0, 1, 0, getString(R.string.menu_anadir));
            menu.add(0, 2, 1, getString(R.string.menu_eliminar));
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (item.getItemId() == 1) {
            mostrarDialogoAnadir();
            return true;
        } else if (item.getItemId() == 2 && info != null) {
            listaCompra.remove(info.position);
            shoppingAdapter.notifyDataSetChanged();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
