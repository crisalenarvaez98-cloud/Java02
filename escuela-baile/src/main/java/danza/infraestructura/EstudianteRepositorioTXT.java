package danza.infraestructura;

import danza.dominio.Estudiante;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EstudianteRepositorioTXT {

    private String nombreArchivo;

    public EstudianteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Estudiante> getAll() {

        List<Estudiante> lista = new ArrayList<>();

        try {
            List<String> lineas = Files.readAllLines(Path.of(nombreArchivo));

            for (String linea : lineas) {

                if (linea.isBlank()) {
                    continue;
                }

                String[] datos = linea.split(";");

                lista.add(new Estudiante(
                    datos[0],
                    datos[1],
                    Integer.parseInt(datos[2]),
                    Double.parseDouble(datos[3])
                ));
            }

        } catch (IOException e) {
            throw new RuntimeException("Error al leer estudiantes", e);
        }

        return lista;
    }
}