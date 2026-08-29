// AjustarCortinaRunnable | Juha (CraftPlay777)
// Ajusta el ancho de la "cortina" que oculta parte de la imagen de progreso, según el porcentaje
package com.craftplay777.detectivecat;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

public class AjustarCortinaRunnable implements Runnable {

    private FrameLayout contenedor;
    private View cortina;
    private int porcentaje;

    public AjustarCortinaRunnable(FrameLayout contenedor, View cortina, int porcentaje) {
        this.contenedor = contenedor;
        this.cortina = cortina;
        this.porcentaje = porcentaje;
    }

    @Override
    public void run() {
        int anchoTotal = contenedor.getWidth();
        int anchoOculto = anchoTotal * (100 - porcentaje) / 100;
        ViewGroup.LayoutParams lp = cortina.getLayoutParams();
        lp.width = anchoOculto;
        cortina.setLayoutParams(lp);
    }
}
