package com.example.listdelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class SpinnerImageAdapter extends BaseAdapter {
    private Context contexto;
    private List<Item> opciones;

    public SpinnerImageAdapter(Context contexto, List<Item> opciones) {
        this.contexto = contexto;
        this.opciones = opciones;
    }

    @Override
    public int getCount() {
        return opciones.size();
    }

    @Override
    public Object getItem(int position) {
        return opciones.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, convertView, parent);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, convertView, parent);
    }

    private View crearVista(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(contexto).inflate(R.layout.item_spinner, parent, false);
        }

        ImageView ivImagen = convertView.findViewById(R.id.ivSpinnerImagen);
        TextView tvNombre = convertView.findViewById(R.id.tvSpinnerNombre);

        Item opcion = opciones.get(position);
        ivImagen.setImageResource(opcion.getImagen());
        tvNombre.setText(opcion.getNombre());

        return convertView;
    }
}
