// RegenerarReceiver | Juha (CraftPlay777)
// Al presionar "Regenerar": vuelve a elegir un dato nuevo
package com.craftplay777.detectivecat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class RegenerarReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context contexto, Intent intent) {
        new Thread(new FetchRunnable(contexto)).start();
    }
}
