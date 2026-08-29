// ProgresoHelper | Juha (CraftPlay777)
// Calcula el porcentaje de progreso según cuántos datos se mostraron (no según los confirmados)
package com.craftplay777.detectivecat;

import android.content.Context;
import android.content.SharedPreferences;

public class ProgresoHelper {

    public static final int TOTAL_DATOS = 440;

    public static int calcularPorcentaje(Context contexto) {
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);
        int mostrados = prefs.getInt("contador_vistos", 0);
        int porcentaje = (int) (mostrados * 100.0 / TOTAL_DATOS);
        if (porcentaje > 100) porcentaje = 100;
        return porcentaje;
    }
}
