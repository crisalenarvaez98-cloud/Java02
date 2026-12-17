package danza.infraestructura;

import danza.dominio.Profesor;
import com.google.gson.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProfesorRepositorioJSON {

    private String nombreArchivo;

    public ProfesorRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public List<Profesor> getAll() {

        List<Profesor> lista = new ArrayList<>();

        try {
            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray elementos = JsonParser.parseString(contenido).getAsJsonArray();

            for (JsonElement elemento : elementos) {

                JsonObject fila = elemento.getAsJsonObject();

                lista.add(new Profesor(
                    fila.get("cedula").getAsString(),
                    fila.get("nombre").getAsString(),
                    fila.get("especialidad").getAsString()
                ));
            }

        } catch (IOException e) {
            throw new RuntimeException("Error al leer JSON de profesores", e);
        }

        return lista;
    }
}