// GenerarNotificacionListener | Juha (CraftPlay777)
// Dispara manualmente la búsqueda de un nuevo dato y su notificación
package com.craftplay777.detectivecat;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

public class GenerarNotificacionListener implements View.OnClickListener {

    private Context contexto;

    public GenerarNotificacionListener(Context contexto) {
        this.contexto = contexto;
    }

    @Override
    public void onClick(View v) {
        new Thread(new FetchRunnable(contexto)).start();
        Toast.makeText(contexto, "Generando notificación...", Toast.LENGTH_SHORT).show();
    }
}
