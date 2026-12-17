package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MedicinaFormulario {
    // Atributos
    private JPanel panelPrincipal;
    private JTextField txtCodigo, txtNombre, txtLaboratorio;
    private JButton btnGrabar, btnBorrar;

    // Constructor
    public MedicinaFormulario() {
        // 1. Etiquetas y campos en GridLayout (3 filas, 2 columnas)
        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 5, 5));
        panelCampos.add(new JLabel("Codigo"));
        txtCodigo = new JTextField(5);
        panelCampos.add(txtCodigo);

        panelCampos.add(new JLabel("Medicina"));
        txtNombre = new JTextField(5);
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Laboratorio"));
        txtLaboratorio = new JTextField(5);
        panelCampos.add(txtLaboratorio);

        // 2. Botones
        JPanel panelBotones = new JPanel();
        btnGrabar = new JButton("Grabar");
        btnBorrar = new JButton("Borrar");
        panelBotones.add(btnGrabar);
        panelBotones.add(btnBorrar);

        // 3. Panel contenedor del formulario
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(panelCampos, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
    }

    // Método igual al de MedicinaTabla para entregar el panel
    public JPanel getPanel() {
        return panelPrincipal;
    }
}
