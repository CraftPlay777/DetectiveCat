// CentroVista | Juha (CraftPlay777)
// Contenido de Centro: imagen de progreso, porcentaje, datos leídos, neuronas, datos mostrados y efecto al 100%
package com.craftplay777.detectivecat;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class CentroVista {

    public static View crear(Context contexto) {
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);
        int datosAprendidos = prefs.getInt("total_aprendidos", 0);
        int neuronasTotales = prefs.getInt("neuronas_totales", 0);
        int datosMostrados = prefs.getInt("contador_vistos", 0);
        int porcentaje = ProgresoHelper.calcularPorcentaje(contexto);

        if (porcentaje >= 100 && !prefs.getBoolean("efecto_100_mostrado", false)) {
            prefs.edit().putBoolean("efecto_100_mostrado", true).apply();
            if (contexto instanceof Activity) {
                EfectoCelebracionHelper.mostrar((Activity) contexto);
            }
        }

        LinearLayout raiz = new LinearLayout(contexto);
        raiz.setOrientation(LinearLayout.VERTICAL);
        raiz.setGravity(Gravity.CENTER);
        raiz.setPadding(60, 60, 60, 60);

        View imagenProgreso = ImagenProgresoHelper.crear(contexto, porcentaje);
        LinearLayout.LayoutParams paramsImagen = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 400);

        TextView tvPorcentaje = new TextView(contexto);
        tvPorcentaje.setText(porcentaje + "% de neuronas");
        tvPorcentaje.setTextSize(16f);
        tvPorcentaje.setTextColor(TemaHelper.colorTexto(contexto));
        tvPorcentaje.setGravity(Gravity.CENTER);
        tvPorcentaje.setPadding(0, 20, 0, 100);

        TextView tvTitulo = new TextView(contexto);
        tvTitulo.setText("Centro");
        tvTitulo.setTextSize(24f);
        tvTitulo.setTextColor(TemaHelper.colorTexto(contexto));
        tvTitulo.setGravity(Gravity.CENTER);
        tvTitulo.setPadding(0, 0, 0, 60);

        TextView tvDatos = new TextView(contexto);
        tvDatos.setText("Datos leídos: " + datosAprendidos);
        tvDatos.setTextSize(18f);
        tvDatos.setTextColor(TemaHelper.colorTexto(contexto));
        tvDatos.setGravity(Gravity.CENTER);
        tvDatos.setPadding(0, 0, 0, 30);

        TextView tvNeuronas = new TextView(contexto);
        tvNeuronas.setText("Neuronas ganadas: " + neuronasTotales);
        tvNeuronas.setTextSize(18f);
        tvNeuronas.setTextColor(TemaHelper.colorTexto(contexto));
        tvNeuronas.setGravity(Gravity.CENTER);
        tvNeuronas.setPadding(0, 0, 0, 30);

        TextView tvMostrados = new TextView(contexto);
        tvMostrados.setText("Datos mostrados: " + datosMostrados);
        tvMostrados.setTextSize(18f);
        tvMostrados.setTextColor(TemaHelper.colorTexto(contexto));
        tvMostrados.setGravity(Gravity.CENTER);
        tvMostrados.setPadding(0, 0, 0, 50);

        Button botonGenerar = new Button(contexto);
        botonGenerar.setText("Generar notificación");
        botonGenerar.setOnClickListener(new GenerarNotificacionListener(contexto));

        raiz.addView(imagenProgreso, paramsImagen);
        raiz.addView(tvPorcentaje);
        raiz.addView(tvTitulo);
        raiz.addView(tvDatos);
        raiz.addView(tvNeuronas);
        raiz.addView(tvMostrados);
        raiz.addView(botonGenerar);

        return raiz;
    }
}
