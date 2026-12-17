package danza.presentacion;

import danza.dominio.Profesor;
import java.util.List;

public class ProfesorConsola {

    public void show(List<Profesor> lista) {

        int contador = 0;

        System.out.println("LISTA DE PROFESORES");

        for (Profesor profesor : lista) {
            contador++;

            System.out.println(contador + ") " +
                profesor.getCedula() + " - " +
                profesor.getNombre() + " - " +
                profesor.getEspecialidad());
        }
    }
}