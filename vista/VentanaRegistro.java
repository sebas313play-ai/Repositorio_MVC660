package vista;

import javax.swing.*;
import java.awt.event.*;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class VentanaRegistro extends JDialog implements ActionListener {

    private Coordinador c;
    private JTextField nombre, doc, edad;
    private JButton guardar;
    // Añadimos etiquetas para que el usuario sepa qué ingresar
    private JLabel lblNombre, lblDoc, lblEdad;

    public VentanaRegistro(JFrame p, boolean m) {
        super(p, m);
        setSize(350, 250); // Un poco más grande para que quepa todo bien
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Registro de Personas");

        // Inicializar Etiquetas
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 20, 80, 25);
        add(lblNombre);

        lblDoc = new JLabel("Documento:");
        lblDoc.setBounds(30, 60, 80, 25);
        add(lblDoc);

        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(30, 100, 80, 25);
        add(lblEdad);

        // Inicializar Campos de texto
        nombre = new JTextField();
        doc = new JTextField();
        edad = new JTextField();

        nombre.setBounds(120, 20, 180, 25);
        doc.setBounds(120, 60, 180, 25);
        edad.setBounds(120, 100, 180, 25);

        guardar = new JButton("Guardar");
        guardar.setBounds(120, 150, 100, 30);

        add(nombre);
        add(doc);
        add(edad);
        add(guardar);

        guardar.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) {
        this.c = c;
    }

    public void limpiarFormulario() {
        nombre.setText("");
        doc.setText("");
        edad.setText("");
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == guardar) {
            try {
                PersonaDTO p = new PersonaDTO();
                p.setNombre(nombre.getText());
                p.setDocumento(doc.getText());
                p.setEdad(Integer.parseInt(edad.getText()));

                String respuesta = c.registrarPersona(p);

                if (respuesta.equals("ok")) {
                    JOptionPane.showMessageDialog(this, "Guardado exitosamente");
                    limpiarFormulario();
                    this.dispose(); // Cierra la ventana tras guardar
                } else {
                    JOptionPane.showMessageDialog(this, "Error: El documento ya existe", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La edad debe ser un número válido", "Error de datos",
                        JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}