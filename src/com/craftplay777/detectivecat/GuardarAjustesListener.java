// GuardarAjustesListener | Juha (CraftPlay777)
// Guarda tema, repetir datos y categoría preferida, y refresca la interfaz
package com.craftplay777.detectivecat;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.Toast;

public class GuardarAjustesListener implements View.OnClickListener {

    private AjustesVista vista;
    private MainActivity actividad;

    public GuardarAjustesListener(AjustesVista vista, MainActivity actividad) {
        this.vista = vista;
        this.actividad = actividad;
    }

    @Override
    public void onClick(View v) {
        SharedPreferences prefs = actividad.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);
        prefs.edit()
                .putString("tema", vista.obtenerTemaSeleccionado())
                .putBoolean("repetir_datos", vista.obtenerRepetirSeleccionado())
                .putString("categoria_preferida", vista.obtenerCategoriaSeleccionada())
                .apply();

        Toast.makeText(actividad, "Ajustes guardados", Toast.LENGTH_SHORT).show();
        actividad.refrescar();
    }
}
