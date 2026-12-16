package danza.dominio;

public class Estudiante {

    private String cedula;
    private String nombre;
    private int edad;
    private double peso;

    public Estudiante(String cedula, String nombre, int edad, double peso) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    public String getCedula() {
        return this.cedula;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public double getPeso() {
        return this.peso;
    }
}