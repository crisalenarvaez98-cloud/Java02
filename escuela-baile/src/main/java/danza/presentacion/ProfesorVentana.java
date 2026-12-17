package danza.presentacion;

import danza.dominio.Profesor;
import java.util.List;
import javax.swing.*;

public class ProfesorVentana extends JFrame {

    public ProfesorVentana(List<Profesor> lista) {

        setTitle("Escuela de Baile - Profesores");
        setSize(700, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columnas = {"Cedula", "Nombre", "Especialidad"};

        Object[][] datos = new Object[lista.size()][3];

        int i = 0;

        for (Profesor profesor : lista) {
            datos[i][0] = profesor.getCedula();
            datos[i][1] = profesor.getNombre();
            datos[i][2] = profesor.getEspecialidad();
            i++;
        }

        JTable tabla = new JTable(datos, columnas);
        tabla.setDefaultEditor(Object.class, null);

        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll);
    }
}