package danza;

import danza.presentacion.EstudianteVentana;
import danza.presentacion.ProfesorVentana;
import danza.dominio.Estudiante;
import danza.dominio.Profesor;
import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        // Lista de estudiantes
        List<Estudiante> listaEstudiantes = new ArrayList<>();

        listaEstudiantes.add(new Estudiante("1712345678", "Juan Perez", 20, 68.5));
        listaEstudiantes.add(new Estudiante("1723456789", "Sofia Lopez", 19, 57.2));
        listaEstudiantes.add(new Estudiante("1734567890", "Mateo Garcia", 22, 72.8));
        listaEstudiantes.add(new Estudiante("1745678901", "Valentina Torres", 21, 59.6));
        listaEstudiantes.add(new Estudiante("1756789012", "Daniel Ruiz", 23, 74.3));

        // Lista de profesores
        List<Profesor> listaProfesores = new ArrayList<>();

        listaProfesores.add(new Profesor("0000000001", "Carlos Mendoza", "Salsa"));
        listaProfesores.add(new Profesor("0000000002", "Andrea Morales", "Bachata"));
        listaProfesores.add(new Profesor("0000000003", "Luis Herrera", "Hip Hop"));
        listaProfesores.add(new Profesor("0000000004", "Daniela Castro", "Danza contemporanea"));

        // Interfaces graficas
        SwingUtilities.invokeLater(() -> {

            EstudianteVentana ventanaEstudiantes = new EstudianteVentana(listaEstudiantes);
            ventanaEstudiantes.setVisible(true);

            ProfesorVentana ventanaProfesores = new ProfesorVentana(listaProfesores);
            ventanaProfesores.setLocation(ventanaEstudiantes.getX() + 50,
                                          ventanaEstudiantes.getY() + 80);
            ventanaProfesores.setVisible(true);
        });
    }
}