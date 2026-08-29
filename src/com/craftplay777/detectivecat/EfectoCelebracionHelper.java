// EfectoCelebracionHelper | Juha (CraftPlay777)
// Muestra confeti cayendo por toda la pantalla, la palabra "Yeahh :D" en el centro y reproduce el sonido, por 6 segundos
package com.craftplay777.detectivecat;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EfectoCelebracionHelper {

    private static final int[] CONFETIS = {
            R.drawable.confeti_1, R.drawable.confeti_2, R.drawable.confeti_3,
            R.drawable.confeti_4, R.drawable.confeti_5, R.drawable.confeti_6, R.drawable.confeti_7
    };

    private static final int CANTIDAD_CONFETI = 50;
    private static final long DURACION_TOTAL = 6000;

    public static void mostrar(Activity actividad) {
        ViewGroup contenedorRaiz = (ViewGroup) actividad.findViewById(android.R.id.content);

        FrameLayout overlay = new FrameLayout(actividad);
        FrameLayout.LayoutParams paramsOverlay = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        contenedorRaiz.addView(overlay, paramsOverlay);

        int anchoPantalla = actividad.getResources().getDisplayMetrics().widthPixels;
        int altoPantalla = actividad.getResources().getDisplayMetrics().heightPixels;

        List<Animator> animadores = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < CANTIDAD_CONFETI; i++) {
            ImageView pieza = new ImageView(actividad);
            pieza.setImageResource(CONFETIS[random.nextInt(CONFETIS.length)]);
            FrameLayout.LayoutParams paramsPieza = new FrameLayout.LayoutParams(30, 16);
            paramsPieza.leftMargin = random.nextInt(Math.max(anchoPantalla - 30, 1));
            paramsPieza.topMargin = 0;
            overlay.addView(pieza, paramsPieza);

            float inicioY = -200f - random.nextInt(altoPantalla);
            pieza.setTranslationY(inicioY);

            ObjectAnimator caida = ObjectAnimator.ofFloat(pieza, "translationY", inicioY, altoPantalla + 200f);
            caida.setDuration(3500 + random.nextInt(2500));
            caida.setStartDelay(random.nextInt(800));
            caida.start();
            animadores.add(caida);

            ObjectAnimator giro = ObjectAnimator.ofFloat(pieza, "rotation", 0f, 360f);
            giro.setDuration(900 + random.nextInt(700));
            giro.setRepeatCount(ObjectAnimator.INFINITE);
            giro.start();
            animadores.add(giro);
        }

        LinearLayout filaLetras = new LinearLayout(actividad);
        filaLetras.setOrientation(LinearLayout.HORIZONTAL);
        filaLetras.setGravity(Gravity.CENTER);

        int[] letras = {
                R.drawable.letra_y, R.drawable.letra_e, R.drawable.letra_a,
                R.drawable.letra_h, R.drawable.letra_h
        };
        for (int idLetra : letras) {
            ImageView letra = new ImageView(actividad);
            letra.setImageResource(idLetra);
            LinearLayout.LayoutParams paramsLetra = new LinearLayout.LayoutParams(90, 150);
            paramsLetra.setMargins(4, 0, 4, 0);
            filaLetras.addView(letra, paramsLetra);
        }

        android.view.View espacio = new android.view.View(actividad);
        LinearLayout.LayoutParams paramsEspacio = new LinearLayout.LayoutParams(40, 150);
        filaLetras.addView(espacio, paramsEspacio);

        ImageView dosPuntos = new ImageView(actividad);
        dosPuntos.setImageResource(R.drawable.letra_dospuntos);
        LinearLayout.LayoutParams paramsDosPuntos = new LinearLayout.LayoutParams(30, 150);
        paramsDosPuntos.setMargins(4, 0, 4, 0);
        filaLetras.addView(dosPuntos, paramsDosPuntos);

        ImageView letraD = new ImageView(actividad);
        letraD.setImageResource(R.drawable.letra_d);
        LinearLayout.LayoutParams paramsD = new LinearLayout.LayoutParams(90, 150);
        paramsD.setMargins(4, 0, 4, 0);
        filaLetras.addView(letraD, paramsD);

        FrameLayout.LayoutParams paramsFila = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        paramsFila.gravity = Gravity.CENTER;
        overlay.addView(filaLetras, paramsFila);

        MediaPlayer reproductor = MediaPlayer.create(actividad, R.raw.yeah);
        if (reproductor != null) {
            reproductor.start();
        }

        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new EliminarEfectoRunnable(contenedorRaiz, overlay, reproductor, animadores), DURACION_TOTAL);
    }
}
