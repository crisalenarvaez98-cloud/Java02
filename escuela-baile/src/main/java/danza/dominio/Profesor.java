package danza.dominio;

public class Profesor {

    private String cedula;
    private String nombre;
    private String especialidad;

    public Profesor(String cedula, String nombre, String especialidad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getCedula() {
        return this.cedula;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }
}