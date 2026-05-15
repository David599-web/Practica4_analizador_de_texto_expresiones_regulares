package practica_4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.stream.Collectors;

public class ArchivoDAO {
    private final String RUTA_ARCHIVO = "src/doc/datos.txt";

    public String leerArchivo() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_ARCHIVO))) {
            return br.lines().collect(Collectors.joining("\n"));
        }
    }

    public void guardarArchivo(String contenido) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARCHIVO))) {
            bw.write(contenido);
        }
    }
}