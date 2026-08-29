// ActualizadorReceiver | Juha (CraftPlay777)
// Recibe el aviso de que hubo un cambio (nuevo dato o "He aprendido") y refresca la pantalla si corresponde
package com.craftplay777.detectivecat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class ActualizadorReceiver extends BroadcastReceiver {

    private MainActivity actividad;

    public ActualizadorReceiver(MainActivity actividad) {
        this.actividad = actividad;
    }

    @Override
    public void onReceive(Context contexto, Intent intent) {
        actividad.actualizarSiEstaEnCentro();
    }
}
