package utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import model.RutInvalidoException;

/**
 * Utilidades de validacion de RUT y E/S de archivos .txt.
 */
public final class ValidadorUtils {

    private ValidadorUtils() {
    }

    public static String normalizarRut(String rut) throws RutInvalidoException {
        if (rut == null) {
            throw new RutInvalidoException("El RUT no puede ser nulo.", "");
        }
        String limpio = rut.trim().toUpperCase();
        if (limpio.length() < 3 || !limpio.contains("-")) {
            throw new RutInvalidoException("RUT invalido (debe incluir guion).", rut);
        }
        return limpio;
    }

    public static List<String> leerLineas(String ruta) throws IOException {
        List<String> lineas = new ArrayList<>();
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            return lineas;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.isBlank()) {
                    lineas.add(linea.trim());
                }
            }
        }
        return lineas;
    }

    public static void escribirLineas(String ruta, List<String> lineas) throws IOException {
        File archivo = new File(ruta);
        if (archivo.getParentFile() != null && !archivo.getParentFile().exists()) {
            archivo.getParentFile().mkdirs();
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
            for (String linea : lineas) {
                pw.println(linea);
            }
        }
    }
}