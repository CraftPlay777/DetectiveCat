// ImagenProgresoHelper | Juha (CraftPlay777)
// Carga pensar.png desde los recursos de la app y revela solo el % correspondiente de izquierda a derecha
package com.craftplay777.detectivecat;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

public class ImagenProgresoHelper {

    public static View crear(Context contexto, int porcentaje) {
        FrameLayout contenedor = new FrameLayout(contexto);

        ImageView imagen = new ImageView(contexto);
        imagen.setImageResource(R.drawable.pensar);
        imagen.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams paramsImagen = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT);
        contenedor.addView(imagen, paramsImagen);

        View cortina = new View(contexto);
        cortina.setBackgroundColor(TemaHelper.colorFondo(contexto));
        FrameLayout.LayoutParams paramsCortina = new FrameLayout.LayoutParams(
                0, FrameLayout.LayoutParams.MATCH_PARENT);
        paramsCortina.gravity = Gravity.END;
        contenedor.addView(cortina, paramsCortina);

        contenedor.post(new AjustarCortinaRunnable(contenedor, cortina, porcentaje));

        return contenedor;
    }
}
