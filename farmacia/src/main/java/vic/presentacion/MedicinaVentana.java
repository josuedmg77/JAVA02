package vic.presentacion;

import java.awt.BorderLayout; // <-- Agrega este import
import java.util.List;
import javax.swing.*;
import vic.dominio.Medicina;

public class MedicinaVentana implements MedicinaSalida {
    // Atributos
    private String titulo;
    private int largo;
    private int alto;

    // Constructores
    public MedicinaVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // Métodos
    @Override
    public void show(List<Medicina> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Medicina> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Agregar formulario arriba
        MedicinaFormulario formulario = new MedicinaFormulario();
        ventana.add(formulario.getPanel(), BorderLayout.WEST);

        // Agregar tabla medicina en el centro
        MedicinaTabla tabla = new MedicinaTabla(lista);
        ventana.add(tabla.getPane(), BorderLayout.CENTER);

        ventana.setVisible(true);
    }
}
