// EliminarEfectoRunnable | Juha (CraftPlay777)
// A los 6 segundos: cancela las animaciones, detiene el sonido y quita el overlay de confeti
package com.craftplay777.detectivecat;

import android.animation.Animator;
import android.media.MediaPlayer;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

public class EliminarEfectoRunnable implements Runnable {

    private ViewGroup decor;
    private View overlay;
    private MediaPlayer reproductor;
    private List<Animator> animadores;

    public EliminarEfectoRunnable(ViewGroup decor, View overlay, MediaPlayer reproductor, List<Animator> animadores) {
        this.decor = decor;
        this.overlay = overlay;
        this.reproductor = reproductor;
        this.animadores = animadores;
    }

    @Override
    public void run() {
        for (Animator animador : animadores) {
            animador.cancel();
        }
        try {
            if (reproductor != null) {
                if (reproductor.isPlaying()) {
                    reproductor.stop();
                }
                reproductor.release();
            }
        } catch (Exception e) {
            // el reproductor ya pudo haberse liberado solo, se ignora
        }
        decor.removeView(overlay);
    }
}
