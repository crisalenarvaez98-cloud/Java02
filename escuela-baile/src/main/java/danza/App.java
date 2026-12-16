package danza;

import danza.dominio.Estudiante;
import java.util.ArrayList;
import java.util.List;


public class App {
    public static void main(String[] args) {

        // Lista de estudiantes
        List<Estudiante> listaEstudiantes = new ArrayList<>();
	
	listaEstudiantes.add(new Estudiante("1712345678", "Juan Perez", 20, 68.5));
	listaEstudiantes.add(new Estudiante("1723456789", "Sofia Lopez", 19, 57.2));
	listaEstudiantes.add(new Estudiante("1734567890", "Mateo Garcia", 22, 72.8));

        System.out.println("Lista de estudiantes de la escuela de baile");

        for (Estudiante estudiante : listaEstudiantes) {
            System.out.println("Cedula: " + estudiante.getCedula());
            System.out.println("Nombre: " + estudiante.getNombre());
            System.out.println("Edad: " + estudiante.getEdad());
	    System.out.println("Peso: " + estudiante.getPeso() + " kg");
        }
    }
}