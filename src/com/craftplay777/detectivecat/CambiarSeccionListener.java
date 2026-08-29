// CambiarSeccionListener | Juha (CraftPlay777)
// Cambia la sección visible (Centro/Ajustes) dentro de MainActivity
package com.craftplay777.detectivecat;

import android.view.View;

public class CambiarSeccionListener implements View.OnClickListener {

    private MainActivity actividad;
    private String seccion;

    public CambiarSeccionListener(MainActivity actividad, String seccion) {
        this.actividad = actividad;
        this.seccion = seccion;
    }

    @Override
    public void onClick(View v) {
        actividad.mostrarSeccion(seccion);
    }
}
