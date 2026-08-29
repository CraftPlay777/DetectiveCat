// AjustesVista | Juha (CraftPlay777)
// Contenido de Ajustes: tema, repetir datos, y categoría preferida (todas las secciones)
package com.craftplay777.detectivecat;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;

public class AjustesVista {

    private static final String[] CATEGORIAS = {
            "Matemáticas", "Random", "Lenguaje", "Geografía",
            "Historia", "Naturaleza", "Arte", "Biología", "Cine", "Juegos", "Deporte"
    };

    private RadioButton rbOscuro;
    private RadioButton rbClaro;
    private RadioButton[] rbCategorias;
    private CheckBox checkRepetir;

    public View crear(Context contexto, MainActivity actividad) {
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);

        LinearLayout raiz = new LinearLayout(contexto);
        raiz.setOrientation(LinearLayout.VERTICAL);
        raiz.setPadding(60, 100, 60, 60);

        TextView tvTitulo = new TextView(contexto);
        tvTitulo.setText("Ajustes importantísimos");
        tvTitulo.setTextSize(22f);
        tvTitulo.setTextColor(TemaHelper.colorTexto(contexto));
        tvTitulo.setPadding(0, 0, 0, 40);

        TextView tvTema = new TextView(contexto);
        tvTema.setText("Tema");
        tvTema.setTextSize(16f);
        tvTema.setTextColor(TemaHelper.colorTexto(contexto));
        tvTema.setPadding(0, 0, 0, 10);

        RadioGroup grupoTema = new RadioGroup(contexto);
        rbOscuro = new RadioButton(contexto);
        rbOscuro.setId(View.generateViewId());
        rbOscuro.setText("Oscuro");
        rbOscuro.setTextColor(TemaHelper.colorTexto(contexto));

        rbClaro = new RadioButton(contexto);
        rbClaro.setId(View.generateViewId());
        rbClaro.setText("Claro");
        rbClaro.setTextColor(TemaHelper.colorTexto(contexto));

        grupoTema.addView(rbOscuro);
        grupoTema.addView(rbClaro);

        if (prefs.getString("tema", "oscuro").equals("claro")) {
            rbClaro.setChecked(true);
        } else {
            rbOscuro.setChecked(true);
        }

        checkRepetir = new CheckBox(contexto);
        checkRepetir.setText("Repetir datos");
        checkRepetir.setTextColor(TemaHelper.colorTexto(contexto));
        checkRepetir.setChecked(prefs.getBoolean("repetir_datos", false));
        checkRepetir.setPadding(0, 40, 0, 0);

        TextView tvAdvertenciaRepetir = new TextView(contexto);
        tvAdvertenciaRepetir.setText("! Repite datos cuando se acaben (años y un cuarto)");
        tvAdvertenciaRepetir.setTextSize(12f);
        tvAdvertenciaRepetir.setTextColor(TemaHelper.colorTexto(contexto));
        tvAdvertenciaRepetir.setPadding(40, 0, 0, 30);

        TextView tvCategoria = new TextView(contexto);
        tvCategoria.setText("Categoría preferida");
        tvCategoria.setTextSize(16f);
        tvCategoria.setTextColor(TemaHelper.colorTexto(contexto));
        tvCategoria.setPadding(0, 10, 0, 10);

        RadioGroup grupoCategoria = new RadioGroup(contexto);
        String categoriaActual = prefs.getString("categoria_preferida", "");

        rbCategorias = new RadioButton[CATEGORIAS.length + 1];

        RadioButton rbNinguna = new RadioButton(contexto);
        rbNinguna.setId(View.generateViewId());
        rbNinguna.setText("Ninguna (equilibrado)");
        rbNinguna.setTextColor(TemaHelper.colorTexto(contexto));
        rbNinguna.setChecked(categoriaActual.equals(""));
        grupoCategoria.addView(rbNinguna);
        rbCategorias[0] = rbNinguna;

        for (int i = 0; i < CATEGORIAS.length; i++) {
            RadioButton rb = new RadioButton(contexto);
            rb.setId(View.generateViewId());
            rb.setText(CATEGORIAS[i]);
            rb.setTextColor(TemaHelper.colorTexto(contexto));
            rb.setChecked(categoriaActual.equals(CATEGORIAS[i]));
            grupoCategoria.addView(rb);
            rbCategorias[i + 1] = rb;
        }

        Button botonGuardar = new Button(contexto);
        botonGuardar.setText("Guardar");
        botonGuardar.setOnClickListener(new GuardarAjustesListener(this, actividad));

        raiz.addView(tvTitulo);
        raiz.addView(tvTema);
        raiz.addView(grupoTema);
        raiz.addView(checkRepetir);
        raiz.addView(tvAdvertenciaRepetir);
        raiz.addView(tvCategoria);
        raiz.addView(grupoCategoria);
        raiz.addView(botonGuardar);

        ScrollView scroll = new ScrollView(contexto);
        scroll.addView(raiz);

        return scroll;
    }

    public String obtenerTemaSeleccionado() {
        return rbClaro.isChecked() ? "claro" : "oscuro";
    }

    public boolean obtenerRepetirSeleccionado() {
        return checkRepetir.isChecked();
    }

    public String obtenerCategoriaSeleccionada() {
        for (int i = 1; i < rbCategorias.length; i++) {
            if (rbCategorias[i].isChecked()) {
                return CATEGORIAS[i - 1];
            }
        }
        return "";
    }
}
