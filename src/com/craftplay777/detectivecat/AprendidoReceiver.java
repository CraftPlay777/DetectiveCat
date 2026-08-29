// AprendidoReceiver | Juha (CraftPlay777)
// Al presionar "He aprendido": otorga neuronas aleatorias (5-12), suma al progreso y quita el botón de la notificación
package com.craftplay777.detectivecat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import java.util.Random;

public class AprendidoReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context contexto, Intent intent) {
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);

        if (prefs.getBoolean("aprendido_actual", false)) {
            return;
        }

        Random random = new Random();
        int neuronasGanadas = 5 + random.nextInt(8);

        int totalPrevio = prefs.getInt("neuronas_totales", 0);
        int aprendidosPrevio = prefs.getInt("total_aprendidos", 0);

        prefs.edit()
                .putInt("neuronas_totales", totalPrevio + neuronasGanadas)
                .putInt("total_aprendidos", aprendidosPrevio + 1)
                .putBoolean("aprendido_actual", true)
                .apply();

        NotificationHelper.actualizarTrasAprender(contexto);
    }
}
