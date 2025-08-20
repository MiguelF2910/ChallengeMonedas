//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.aluraCursos.FloresReyes.Monedas;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainRequest {
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/f11450da711022525ba0917b/latest/";

    public MainRequest() {
    }

    public static String obtenerDatosAPI(String codigoMoneda) throws Exception {
        String urlStr = "https://v6.exchangerate-api.com/v6/f11450da711022525ba0917b/latest/" + codigoMoneda;
        URL url = new URL(urlStr);
        HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        connection.setRequestMethod("GET");
        int responseCode = connection.getResponseCode();


        if (responseCode != 200) {
            throw new RuntimeException("Error en la conexión: " + responseCode);
        } else {
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuffer response = new StringBuffer();

            String inputLine;
            while((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }

            in.close();
            return response.toString();
        }
    }

    public static double obtenerTasaDeCambio(String codigoMonedaOrigen, String codigoMonedaDestino) throws Exception {
        String respuestaAPI = obtenerDatosAPI(codigoMonedaOrigen);
        Gson gson = new Gson();
        JsonObject jsonResponse = (JsonObject)gson.fromJson(respuestaAPI, JsonObject.class);
        if (!jsonResponse.has("conversion_rates")) {
            throw new RuntimeException("La respuesta de la API no contiene tasas de cambio.");
        } else {
            JsonObject rates = jsonResponse.getAsJsonObject("conversion_rates");
            if (!rates.has(codigoMonedaDestino)) {
                throw new RuntimeException("La tasa de cambio para la moneda " + codigoMonedaDestino + " no está disponible.");
            } else {
                return rates.get(codigoMonedaDestino).getAsDouble();
            }
        }
    }

    public static double convertir(String codigoMonedaOrigen, String codigoMonedaDestino, double cantidad) throws Exception {
        double tasaDeCambio = obtenerTasaDeCambio(codigoMonedaOrigen, codigoMonedaDestino);
        return cantidad * tasaDeCambio;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Double> monedas = new HashMap<>();
        monedas.put("USD", 1.0);
        monedas.put("AED", 3.6725);
        monedas.put("AFN", 69.1704);
        monedas.put("ALL", 83.2917);
        monedas.put("AMD", 383.2031);
        monedas.put("ANG", 1.79);
        monedas.put("AOA", 920.1844);
        monedas.put("ARS", 1292.33);
        monedas.put("AUD", 1.5462);
        monedas.put("AWG", 1.79);
        monedas.put("AZN", 1.7);
        monedas.put("BAM", 1.6782);
        monedas.put("BBD", 2.0);
        monedas.put("BDT", 121.4794);
        monedas.put("BGN", 1.6778);
        monedas.put("BHD", 0.376);
        monedas.put("BIF", 2972.3913);
        monedas.put("BMD", 1.0);
        monedas.put("BND", 1.2844);
        monedas.put("BOB", 6.9226);
        monedas.put("BRL", 5.4435);
        monedas.put("BSD", 1.0);
        monedas.put("BTN", 87.0649);
        monedas.put("BWP", 13.7348);
        monedas.put("BYN", 3.1968);
        monedas.put("BZD", 2.0);
        monedas.put("CAD", 1.3851);
        monedas.put("CHF", 0.8071);
        monedas.put("CLP", 964.0164);
        monedas.put("CNY", 7.1836);
        monedas.put("COP", 4016.1485);
        monedas.put("CRC", 504.9969);
        monedas.put("MXN", 18.8131);
        monedas.put("EUR", 0.8581);
        monedas.put("JPY", 147.708);
        monedas.put("GBP", 0.741);
        monedas.put("ARS", 1292.33);

        try {
            int i =1 ;
            for (String clave : monedas.keySet()) {
                System.out.println(i + ". " + clave);
                i++;
            }


            System.out.print("Ingresa el código de la Moneda de origen: ");
            String codigoMonedaOrigen = scanner.nextLine().toUpperCase();
            System.out.print("Ingresa el código de la Moneda de destino: ");
            String codigoMonedaDestino = scanner.nextLine().toUpperCase();
            System.out.print("Ingresa la cantidad a convertir: ");
            double cantidad = scanner.nextDouble();
            double resultado = convertir(codigoMonedaOrigen, codigoMonedaDestino, cantidad);
            System.out.println("Conversión: " + cantidad + " " + codigoMonedaOrigen + " a " + codigoMonedaDestino + " = " + resultado);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }

    }
}
