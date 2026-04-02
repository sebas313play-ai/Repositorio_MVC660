package vista;

import javax.swing.*;
import java.awt.event.*;
import controlador.Coordinador;

public class VentanaLogin extends JFrame implements ActionListener {

    private Coordinador c;
    private JTextField user;
    private JPasswordField pass;
    private JButton btnIngresar;

    public VentanaLogin() {
        setSize(300, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Acceso al Sistema");

        add(new JLabel("Usuario:")).setBounds(50, 20, 80, 25);
        user = new JTextField();
        user.setBounds(50, 45, 180, 25);
        add(user);

        add(new JLabel("Contraseña:")).setBounds(50, 80, 80, 25);
        pass = new JPasswordField();
        pass.setBounds(50, 105, 180, 25);
        add(pass);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(90, 150, 100, 30);
        add(btnIngresar);

        btnIngresar.addActionListener(this);
    }

    public void setCoordinador(Coordinador c) {
        this.c = c;
    }

    public void actionPerformed(ActionEvent e) {
        String usuario = user.getText();
        String clave = new String(pass.getPassword());

        // Validación simple "quemada" en código
        if (usuario.equals("admin") && clave.equals("1234")) {
            this.dispose();
            c.mostrarVentanaPrincipal();
        } else {
            JOptionPane.showMessageDialog(this, "Acceso denegado", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
