package danza.presentacion;

import danza.dominio.Estudiante;
import java.util.List;
import javax.swing.*;

public class EstudianteVentana extends JFrame {

    public EstudianteVentana(List<Estudiante> lista) {

        setTitle("Escuela de Baile - Estudiantes");
        setSize(700, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columnas = {"Cedula", "Nombre", "Edad", "Peso (kg)"};

        Object[][] datos = new Object[lista.size()][4];

        int i = 0;

        for (Estudiante estudiante : lista) {
            datos[i][0] = estudiante.getCedula();
            datos[i][1] = estudiante.getNombre();
            datos[i][2] = estudiante.getEdad();
            datos[i][3] = estudiante.getPeso();
            i++;
        }

        JTable tabla = new JTable(datos, columnas);
        tabla.setDefaultEditor(Object.class, null);

        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll);
    }
}