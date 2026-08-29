// MainActivity | Juha (CraftPlay777)
// Pantalla principal con barra de navegación inferior, empieza en Centro, se actualiza en vivo
package com.craftplay777.detectivecat;

import android.app.Activity;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private FrameLayout contenedorContenido;
    private String seccionActual = "centro";
    private ActualizadorReceiver receptorActualizacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("detectivecat", MODE_PRIVATE);
        if (!prefs.contains("actual_titulo")) {
            new Thread(new FetchRunnable(this)).start();
        }

        receptorActualizacion = new ActualizadorReceiver(this);

        construirInterfaz();
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(receptorActualizacion, new IntentFilter(Eventos.ACCION_ACTUALIZAR));
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(receptorActualizacion);
    }

    public void actualizarSiEstaEnCentro() {
        if (seccionActual.equals("centro")) {
            mostrarSeccion("centro");
        }
    }

    private void construirInterfaz() {
        LinearLayout raizCompleta = new LinearLayout(this);
        raizCompleta.setOrientation(LinearLayout.VERTICAL);
        raizCompleta.setBackgroundColor(TemaHelper.colorFondo(this));

        contenedorContenido = new FrameLayout(this);
        LinearLayout.LayoutParams paramsContenido = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        raizCompleta.addView(contenedorContenido, paramsContenido);

        LinearLayout barraNav = crearBarraNav();
        LinearLayout.LayoutParams paramsNav = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        raizCompleta.addView(barraNav, paramsNav);

        setContentView(raizCompleta);

        mostrarSeccion(seccionActual);
    }

    private LinearLayout crearBarraNav() {
        LinearLayout barra = new LinearLayout(this);
        barra.setOrientation(LinearLayout.HORIZONTAL);
        barra.setBackgroundColor(TemaHelper.colorTarjeta(this));
        barra.setPadding(0, 16, 0, 16);

        View itemCentro = crearItemNav(R.drawable.ic_home, "Centro");
        itemCentro.setOnClickListener(new CambiarSeccionListener(this, "centro"));

        View itemAjustes = crearItemNav(R.drawable.ic_settings, "Ajustes");
        itemAjustes.setOnClickListener(new CambiarSeccionListener(this, "ajustes"));

        LinearLayout.LayoutParams paramsItem = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);

        barra.addView(itemCentro, paramsItem);
        barra.addView(itemAjustes, paramsItem);

        return barra;
    }

    private View crearItemNav(int idIcono, String texto) {
        LinearLayout contenedor = new LinearLayout(this);
        contenedor.setOrientation(LinearLayout.VERTICAL);
        contenedor.setGravity(Gravity.CENTER);
        contenedor.setPadding(10, 8, 10, 8);

        ImageView icono = new ImageView(this);
        icono.setImageResource(idIcono);
        LinearLayout.LayoutParams paramsIcono = new LinearLayout.LayoutParams(48, 48);
        icono.setLayoutParams(paramsIcono);

        TextView etiqueta = new TextView(this);
        etiqueta.setText(texto);
        etiqueta.setTextSize(11f);
        etiqueta.setTextColor(TemaHelper.colorTexto(this));
        etiqueta.setGravity(Gravity.CENTER);
        etiqueta.setPadding(0, 6, 0, 0);

        contenedor.addView(icono);
        contenedor.addView(etiqueta);

        return contenedor;
    }

    public void mostrarSeccion(String seccion) {
        seccionActual = seccion;
        contenedorContenido.removeAllViews();
        if (seccion.equals("ajustes")) {
            contenedorContenido.addView(new AjustesVista().crear(this, this));
        } else {
            contenedorContenido.addView(CentroVista.crear(this));
        }
    }

    public void refrescar() {
        construirInterfaz();
    }
}
