// FetchRunnable | Juha (CraftPlay777)
// Descarga datos.json (o usa la caché), elige un dato al azar; repite el ciclo si "Repetir datos" está activo
package com.craftplay777.detectivecat;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FetchRunnable implements Runnable {

    private static final String URL_DATOS = "https://DetectiveCat777.github.io/datos.json";
    private static final String NOMBRE_CACHE = "datos_cache.json";
    private Context contexto;

    public FetchRunnable(Context contexto) {
        this.contexto = contexto;
    }

    @Override
    public void run() {
        String json;
        try {
            json = descargar(URL_DATOS);
            guardarEnCache(json);
        } catch (Exception e) {
            json = leerDeCache();
            if (json == null) {
                NotificationHelper.mostrar(contexto, "Detective Cat", "Sin conexión y sin datos guardados todavía.");
                return;
            }
        }

        try {
            elegirYMostrar(json);
        } catch (Exception e) {
            NotificationHelper.mostrar(contexto, "Detective Cat", "Error al leer los datos.");
        }
    }

    private void elegirYMostrar(String json) throws Exception {
        JSONObject raiz = new JSONObject(json);
        SharedPreferences prefs = contexto.getSharedPreferences("detectivecat", Context.MODE_PRIVATE);
        String categoriaPreferida = prefs.getString("categoria_preferida", "");

        List<String[]> candidatos = construirCandidatos(raiz, prefs, categoriaPreferida);

        if (candidatos.isEmpty() && prefs.getBoolean("repetir_datos", false)) {
            reiniciarVistos(raiz, prefs);
            candidatos = construirCandidatos(raiz, prefs, categoriaPreferida);
        }

        if (candidatos.isEmpty()) {
            NotificationHelper.mostrar(contexto, "Detective Cat", "No hay más datos, luego habrán más.");
            return;
        }

        Random random = new Random();
        String[] elegido = candidatos.get(random.nextInt(candidatos.size()));

        prefs.edit()
                .putBoolean(elegido[2], true)
                .putInt("contador_vistos", prefs.getInt("contador_vistos", 0) + 1)
                .apply();

        String titulo = "{" + elegido[0] + "}";
        NotificationHelper.mostrar(contexto, titulo, elegido[1]);
    }

    private List<String[]> construirCandidatos(JSONObject raiz, SharedPreferences prefs, String categoriaPreferida) throws Exception {
        List<String[]> candidatos = new ArrayList<>();
        java.util.Iterator<String> it = raiz.keys();
        while (it.hasNext()) {
            String seccion = it.next();
            JSONArray datos = raiz.getJSONArray(seccion);
            for (int i = 0; i < datos.length(); i++) {
                String dato = datos.getString(i);
                String clave = "visto_" + seccion + "_" + i;
                if (!prefs.getBoolean(clave, false)) {
                    String[] candidato = new String[]{seccion, dato, clave};
                    candidatos.add(candidato);
                    if (seccion.equals(categoriaPreferida)) {
                        candidatos.add(candidato);
                        candidatos.add(candidato);
                    }
                }
            }
        }
        return candidatos;
    }

    private void reiniciarVistos(JSONObject raiz, SharedPreferences prefs) throws Exception {
        SharedPreferences.Editor editor = prefs.edit();
        java.util.Iterator<String> it = raiz.keys();
        while (it.hasNext()) {
            String seccion = it.next();
            JSONArray datos = raiz.getJSONArray(seccion);
            for (int i = 0; i < datos.length(); i++) {
                editor.putBoolean("visto_" + seccion + "_" + i, false);
            }
        }
        editor.apply();
    }

    private String descargar(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setConnectTimeout(8000);
        con.setReadTimeout(8000);
        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String linea;
        while ((linea = reader.readLine()) != null) sb.append(linea);
        reader.close();
        return sb.toString();
    }

    private void guardarEnCache(String json) {
        try {
            File archivo = new File(contexto.getFilesDir(), NOMBRE_CACHE);
            FileOutputStream salida = new FileOutputStream(archivo);
            salida.write(json.getBytes("UTF-8"));
            salida.close();
        } catch (Exception e) {
            // si falla el guardado en caché, se sigue sin caché actualizada
        }
    }

    private String leerDeCache() {
        try {
            File archivo = new File(contexto.getFilesDir(), NOMBRE_CACHE);
            if (!archivo.exists()) return null;
            BufferedReader reader = new BufferedReader(new FileReader(archivo));
            StringBuilder sb = new StringBuilder();
            String linea;
            while ((linea = reader.readLine()) != null) sb.append(linea);
            reader.close();
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }
}
