package vic.presentacion;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import vic.dominio.Medicina;

public class MedicinaTabla {
    // Atributos
    private JScrollPane panel;

    // Constructor
    public MedicinaTabla(List<Medicina> lista) {
        // Configurar la tabla
        String[] columnas = {"Codigo", "Medicina", "Laboratorio"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Medicina medicina : lista) {
            Object[] fila = {
                medicina.getCodigo(),
                medicina.getNombre(),
                medicina.getLaboratorio() // Sin punto y coma y con 'L' mayúscula
            };
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    } // <-- Faltaba cerrar el constructor

    // Métodos
    public JScrollPane getPane() {
        return panel;
    }
} // <-- Faltaba cerrar la clase

