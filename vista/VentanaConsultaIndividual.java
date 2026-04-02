package vista;

import javax.swing.*;
import java.awt.event.*;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class VentanaConsultaIndividual extends JDialog implements ActionListener {

    private Coordinador c;
    private JTextField txtDoc, txtNombre, txtEdad;
    private JButton btnBuscar;
    private JLabel lblDoc, lblNombre, lblEdad;

    public VentanaConsultaIndividual(JFrame p, boolean m) {
        super(p, m);
        setSize(350, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Consultar Persona");

        // Etiquetas
        lblDoc = new JLabel("Documento:");
        lblDoc.setBounds(30, 20, 80, 25);
        add(lblDoc);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 60, 80, 25);
        add(lblNombre);

        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(30, 100, 80, 25);
        add(lblEdad);

        // Campos (el nombre y edad los ponemos editables false para que solo sean de
        // lectura)
        txtDoc = new JTextField();
        txtDoc.setBounds(120, 20, 100, 25);
        add(txtDoc);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 60, 180, 25);
        txtNombre.setEditable(false);
        add(txtNombre);

        txtEdad = new JTextField();
        txtEdad.setBounds(120, 100, 180, 25);
        txtEdad.setEditable(false);
        add(txtEdad);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(230, 20, 80, 25);
        add(btnBuscar);

        btnBuscar.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) {
        this.c = c;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBuscar) {
            PersonaDTO p = c.consultarPersona(txtDoc.getText());
            if (p != null) {
                txtNombre.setText(p.getNombre());
                txtEdad.setText(String.valueOf(p.getEdad()));
            } else {
                JOptionPane.showMessageDialog(this, "Persona no encontrada");
                txtNombre.setText("");
                txtEdad.setText("");
            }
        }
    }
}