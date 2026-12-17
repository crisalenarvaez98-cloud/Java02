package danza;

import danza.dominio.*;
import danza.infraestructura.*;
import danza.presentacion.*;
import java.util.List;
import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) {

        Configuracion config = new Configuracion();

        List<Estudiante> listaEstudiantes;
        List<Profesor> listaProfesores;

        // Seleccion del tipo de archivo
        switch (config.getTipoArchivo()) {

            case "TXT" -> {

                EstudianteRepositorioTXT repoEstudiantes =
                    new EstudianteRepositorioTXT(config.getArchivoEstudiantesTXT());

                ProfesorRepositorioTXT repoProfesores =
                    new ProfesorRepositorioTXT(config.getArchivoProfesoresTXT());

                listaEstudiantes = repoEstudiantes.getAll();
                listaProfesores = repoProfesores.getAll();
            }

            case "JSON" -> {

                EstudianteRepositorioJSON repoEstudiantes =
                    new EstudianteRepositorioJSON(config.getArchivoEstudiantesJSON());

                ProfesorRepositorioJSON repoProfesores =
                    new ProfesorRepositorioJSON(config.getArchivoProfesoresJSON());

                listaEstudiantes = repoEstudiantes.getAll();
                listaProfesores = repoProfesores.getAll();
            }

            default -> {
                throw new RuntimeException("Tipo de archivo no contemplado");
            }
        }

        // Seleccion del tipo de salida
        switch (config.getTipoSalida()) {

            case "Consola" -> {

                EstudianteConsola estudianteConsola =
                    new EstudianteConsola();

                ProfesorConsola profesorConsola =
                    new ProfesorConsola();

                estudianteConsola.show(listaEstudiantes);
                profesorConsola.show(listaProfesores);
            }

            case "Ventana" -> {

                SwingUtilities.invokeLater(() -> {

                    EstudianteVentana ventanaEstudiantes =
                        new EstudianteVentana(listaEstudiantes);

                    ventanaEstudiantes.setVisible(true);

                    ProfesorVentana ventanaProfesores =
                        new ProfesorVentana(listaProfesores);

                    ventanaProfesores.setLocation(
                        ventanaEstudiantes.getX() + 50,
                        ventanaEstudiantes.getY() + 80
                    );

                    ventanaProfesores.setVisible(true);
                });
            }

            default -> {
                throw new RuntimeException("Tipo de salida no contemplado");
            }
        }
    }
}