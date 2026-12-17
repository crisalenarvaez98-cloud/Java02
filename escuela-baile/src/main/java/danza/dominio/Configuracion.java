package danza.dominio;

import com.google.gson.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Configuracion {

    private static final String ARCHIVOCONFIG = "config.json";

    private String tipoArchivo;
    private String tipoSalida;
    private String archivoEstudiantesTXT;
    private String archivoProfesoresTXT;
    private String archivoEstudiantesJSON;
    private String archivoProfesoresJSON;

    public Configuracion() {

        try {
            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));

            JsonObject datos = JsonParser.parseString(contenido).getAsJsonObject();

            this.tipoArchivo = datos.get("tipoArchivo").getAsString();
            this.tipoSalida = datos.get("tipoSalida").getAsString();
            this.archivoEstudiantesTXT = datos.get("archivoEstudiantesTXT").getAsString();
            this.archivoProfesoresTXT = datos.get("archivoProfesoresTXT").getAsString();
            this.archivoEstudiantesJSON = datos.get("archivoEstudiantesJSON").getAsString();
            this.archivoProfesoresJSON = datos.get("archivoProfesoresJSON").getAsString();

        } catch (IOException e) {
            throw new RuntimeException("Error al leer la configuracion", e);
        }
    }

    public String getTipoArchivo() {
        return this.tipoArchivo;
    }

    public String getTipoSalida() {
        return this.tipoSalida;
    }

    public String getArchivoEstudiantesTXT() {
        return this.archivoEstudiantesTXT;
    }

    public String getArchivoProfesoresTXT() {
        return this.archivoProfesoresTXT;
    }

    public String getArchivoEstudiantesJSON() {
        return this.archivoEstudiantesJSON;
    }

    public String getArchivoProfesoresJSON() {
        return this.archivoProfesoresJSON;
    }
}