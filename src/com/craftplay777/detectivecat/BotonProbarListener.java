// BotonProbarListener | Juha (CraftPlay777)
// Listener del botón de prueba, lanza el fetch en un hilo aparte
package com.craftplay777.detectivecat;

import android.content.Context;
import android.view.View;

public class BotonProbarListener implements View.OnClickListener {

    private Context contexto;

    public BotonProbarListener(Context contexto) {
        this.contexto = contexto;
    }

    @Override
    public void onClick(View v) {
        new Thread(new FetchRunnable(contexto)).start();
    }
}
