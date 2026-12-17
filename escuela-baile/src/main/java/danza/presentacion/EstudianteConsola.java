package danza.presentacion;

import danza.dominio.Estudiante;
import java.util.List;

public class EstudianteConsola {

    public void show(List<Estudiante> lista) {

        int contador = 0;

        System.out.println("LISTA DE ESTUDIANTES");

        for (Estudiante estudiante : lista) {
            contador++;

            System.out.println(contador + ") " +
                estudiante.getCedula() + " - " +
                estudiante.getNombre() + " - " +
                estudiante.getEdad() + " - " +
                estudiante.getPeso() + " kg");
        }
    }
}