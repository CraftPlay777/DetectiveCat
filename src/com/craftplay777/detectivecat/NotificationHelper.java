// NotificationHelper | Juha (CraftPlay777)
// Construye la notificación ongoing, expandible, con botones de acción, y avisa a la app si está abierta
package com.craftplay777.detectivecat;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class NotificationHelper {

    private static final String CANAL_ID = "detectivecat_canal";

    public static void mostrar(Context contexto, String titulo, String texto) {
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);
        prefs.edit()
                .putString("actual_titulo", titulo)
                .putString("actual_texto", texto)
                .putBoolean("aprendido_actual", false)
                .apply();

        construir(contexto, titulo, texto, true);
    }

    public static void actualizarTrasAprender(Context contexto) {
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);
        String titulo = prefs.getString("actual_titulo", "Detective Cat");
        String texto = prefs.getString("actual_texto", "");
        construir(contexto, titulo, texto, false);
    }

    private static void construir(Context contexto, String titulo, String texto, boolean mostrarAprendido) {
        NotificationManager nm = (NotificationManager) contexto.getSystemService(Context.NOTIFICATION_SERVICE);

        NotificationChannel canal = new NotificationChannel(
                CANAL_ID, "Detective Cat", NotificationManager.IMPORTANCE_HIGH);
        nm.createNotificationChannel(canal);

        Notification.BigTextStyle estilo = new Notification.BigTextStyle()
                .bigText(texto)
                .setBigContentTitle(titulo);

        Notification.Builder builder = new Notification.Builder(contexto, CANAL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(titulo)
                .setContentText(texto)
                .setStyle(estilo)
                .setOngoing(true)
                .setAutoCancel(false);

        if (mostrarAprendido) {
            Intent intentAprendido = new Intent(contexto, AprendidoReceiver.class);
            PendingIntent piAprendido = PendingIntent.getBroadcast(
                    contexto, 1, intentAprendido, PendingIntent.FLAG_UPDATE_CURRENT);
            builder.addAction(new Notification.Action.Builder(
                    android.R.drawable.checkbox_on_background, "He aprendido", piAprendido).build());
        }

        Intent intentRegenerar = new Intent(contexto, RegenerarReceiver.class);
        PendingIntent piRegenerar = PendingIntent.getBroadcast(
                contexto, 2, intentRegenerar, PendingIntent.FLAG_UPDATE_CURRENT);
        builder.addAction(new Notification.Action.Builder(
                android.R.drawable.ic_menu_revert, "Regenerar", piRegenerar).build());

        nm.notify(1, builder.build());

        contexto.sendBroadcast(new Intent(Eventos.ACCION_ACTUALIZAR));
    }
}
