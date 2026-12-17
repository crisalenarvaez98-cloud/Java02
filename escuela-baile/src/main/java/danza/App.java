package danza;

import danza.dominio.Estudiante;
import danza.dominio.Profesor;
import danza.infraestructura.EstudianteRepositorioTXT;
import danza.infraestructura.ProfesorRepositorioTXT;
import danza.presentacion.EstudianteVentana;
import danza.presentacion.ProfesorVentana;
import javax.swing.SwingUtilities;
import java.util.List;

public class App {
    public static void main(String[] args) {

        // Repositorios TXT
        EstudianteRepositorioTXT repoEstudiantes =
            new EstudianteRepositorioTXT("datos/datosEstudiantes.txt");

        ProfesorRepositorioTXT repoProfesores =
            new ProfesorRepositorioTXT("datos/datosProfesores.txt");

        // Cargar los registros
        List<Estudiante> listaEstudiantes = repoEstudiantes.getAll();
        List<Profesor> listaProfesores = repoProfesores.getAll();

        // Interfaces graficas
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
}