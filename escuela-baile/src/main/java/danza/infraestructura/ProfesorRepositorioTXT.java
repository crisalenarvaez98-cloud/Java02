package danza.infraestructura;

import danza.dominio.Profesor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProfesorRepositorioTXT {

    private String nombreArchivo;

    public ProfesorRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Profesor> getAll() {

        List<Profesor> lista = new ArrayList<>();

        try {
            List<String> lineas = Files.readAllLines(Path.of(nombreArchivo));

            for (String linea : lineas) {

                if (linea.isBlank()) {
                    continue;
                }

                String[] datos = linea.split(";");

                lista.add(new Profesor(
                    datos[0],
                    datos[1],
                    datos[2]
                ));
            }

        } catch (IOException e) {
            throw new RuntimeException("Error al leer profesores", e);
        }

        return lista;
    }
}