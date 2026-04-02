package vista;

import javax.swing.*;
import java.awt.event.*;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class VentanaActualizar extends JDialog implements ActionListener {

    private Coordinador c;
    private JTextField txtDoc, txtNombre, txtEdad;
    private JButton btnBuscar, btnActualizar;
    private JLabel lblDoc, lblNombre, lblEdad;

    public VentanaActualizar(JFrame p, boolean m) {
        super(p, m);
        setSize(350, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Actualizar Datos");

        lblDoc = new JLabel("Documento:");
        lblDoc.setBounds(30, 20, 80, 25);
        add(lblDoc);

        txtDoc = new JTextField();
        txtDoc.setBounds(120, 20, 100, 25);
        add(txtDoc);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(230, 20, 80, 25);
        add(btnBuscar);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 70, 80, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 70, 180, 25);
        add(txtNombre);

        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(30, 110, 80, 25);
        add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(120, 110, 180, 25);
        add(txtEdad);

        btnActualizar = new JButton("Guardar Cambios");
        btnActualizar.setBounds(90, 180, 150, 30);
        btnActualizar.setEnabled(false); // Se activa solo si encuentra a alguien
        add(btnActualizar);

        btnBuscar.addActionListener(this);
        btnActualizar.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) { this.c = c; }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBuscar) {
            PersonaDTO p = c.consultarPersona(txtDoc.getText());
            if (p != null) {
                txtNombre.setText(p.getNombre());
                txtEdad.setText(String.valueOf(p.getEdad()));
                btnActualizar.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, "Persona no encontrada");
            }
        }

        if (e.getSource() == btnActualizar) {
            PersonaDTO p = new PersonaDTO();
            p.setDocumento(txtDoc.getText());
            p.setNombre(txtNombre.getText());
            p.setEdad(Integer.parseInt(txtEdad.getText()));
            
            c.registrarPersona(p); // El HashMap.put reemplaza si el ID ya existe
            JOptionPane.showMessageDialog(this, "Datos actualizados correctamente");
            this.dispose();
        }
    }
}
