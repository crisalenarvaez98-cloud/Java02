package danza.infraestructura;

import danza.dominio.Estudiante;
import com.google.gson.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EstudianteRepositorioJSON {

    private String nombreArchivo;

    public EstudianteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Estudiante> getAll() {

        List<Estudiante> lista = new ArrayList<>();

        try {
            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray elementos = JsonParser.parseString(contenido).getAsJsonArray();

            for (JsonElement elemento : elementos) {

                JsonObject fila = elemento.getAsJsonObject();

                lista.add(new Estudiante(
                    fila.get("cedula").getAsString(),
                    fila.get("nombre").getAsString(),
                    fila.get("edad").getAsInt(),
                    fila.get("peso").getAsDouble()
                ));
            }

        } catch (IOException e) {
            throw new RuntimeException("Error al leer JSON de estudiantes", e);
        }

        return lista;
    }
}