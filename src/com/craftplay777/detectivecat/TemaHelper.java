// TemaHelper | Juha (CraftPlay777)
// Aplica colores según el tema elegido (oscuro/claro) guardado en preferencias
package com.craftplay777.detectivecat;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;

public class TemaHelper {

    public static boolean esClaro(Context contexto) {
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);
        return prefs.getString("tema", "oscuro").equals("claro");
    }

    public static int colorFondo(Context contexto) {
        return esClaro(contexto) ? Color.parseColor("#F2F2F2") : Color.parseColor("#121212");
    }

    public static int colorTarjeta(Context contexto) {
        return esClaro(contexto) ? Color.parseColor("#FFFFFF") : Color.parseColor("#1E1E1E");
    }

    public static int colorTexto(Context contexto) {
        return esClaro(contexto) ? Color.parseColor("#121212") : Color.parseColor("#F2F2F2");
    }
}
