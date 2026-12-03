package com.example.listdelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ShoppingListAdapter extends BaseAdapter {
    private Context contexto;
    private List<Item> lista;

    public ShoppingListAdapter(Context contexto, List<Item> lista) {
        this.contexto = contexto;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(contexto).inflate(R.layout.item_shopping, parent, false);
        }

        ImageView ivImagen = convertView.findViewById(R.id.imagen);
        TextView tvNombre = convertView.findViewById(R.id.nombre);
        TextView tvCantidad = convertView.findViewById(R.id.cantidad);
        ImageButton btnEliminar = convertView.findViewById(R.id.boton);

        Item itemActual = lista.get(position);
        ivImagen.setImageResource(itemActual.getImagen());
        tvNombre.setText(itemActual.getNombre());
        tvCantidad.setText(String.valueOf(itemActual.getCantidad()));

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.remove(position);
                notifyDataSetChanged();
            }
        });

        return convertView;
    }
}
