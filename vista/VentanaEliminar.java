package vista;

import javax.swing.*;
import java.awt.event.*;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class VentanaEliminar extends JDialog implements ActionListener {

    private Coordinador c;
    private JTextField txtDoc;
    private JButton btnEliminar;
    private JLabel lblDoc;

    public VentanaEliminar(JFrame p, boolean m) {
        super(p, m);
        setSize(300, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Eliminar Registro");

        lblDoc = new JLabel("Documento a eliminar:");
        lblDoc.setBounds(30, 30, 150, 25);
        add(lblDoc);

        txtDoc = new JTextField();
        txtDoc.setBounds(30, 60, 220, 25);
        add(txtDoc);

        btnEliminar = new JButton("Eliminar Definitivamente");
        btnEliminar.setBounds(50, 100, 180, 30);
        add(btnEliminar);

        btnEliminar.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) { this.c = c; }

    public void actionPerformed(ActionEvent e) {
        String documento = txtDoc.getText();
        PersonaDTO p = c.consultarPersona(documento);

        if (p != null) {
            int resp = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar a " + p.getNombre() + "?", 
                       "Confirmar", JOptionPane.YES_NO_OPTION);
            
            if (resp == JOptionPane.YES_OPTION) {
                // Necesitas agregar este método 'eliminarPersona' en Coordinador y DAO
                c.eliminarPersona(documento); 
                JOptionPane.showMessageDialog(this, "Registro borrado");
                this.dispose();
            }
        } else {
            JOptionPane.showMessageDialog(this, "El documento no existe");
        }
    }
}
