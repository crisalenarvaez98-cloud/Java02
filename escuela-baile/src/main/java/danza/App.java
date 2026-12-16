package danza;

import danza.presentacion.EstudianteVentana;
import danza.dominio.Estudiante;
import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<Estudiante> listaEstudiantes = new ArrayList<>();

        listaEstudiantes.add(new Estudiante("1712345678", "Juan Perez", 20, 68.5));
        listaEstudiantes.add(new Estudiante("1723456789", "Sofia Lopez", 19, 57.2));
        listaEstudiantes.add(new Estudiante("1734567890", "Mateo Garcia", 22, 72.8));

        SwingUtilities.invokeLater(() -> {
            EstudianteVentana ventana = new EstudianteVentana(listaEstudiantes);
            ventana.setVisible(true);
        });
    }
}