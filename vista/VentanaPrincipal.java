package vista;

import javax.swing.*;
import java.awt.event.*;
import controlador.Coordinador;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Coordinador c;
    // Botones para todas las funciones del CRUD
    private JButton btnRegistrar, btnConsultar, btnListar, btnActualizar, btnEliminar, btnSalir;

    public VentanaPrincipal() {
        setSize(400, 450);
        setTitle("Sistema de Gestión de Personas - MVC");
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Inicialización de botones
        btnRegistrar = new JButton("Registrar Persona");
        btnConsultar = new JButton("Consultar Individual");
        btnListar = new JButton("Ver Lista Completa");
        btnActualizar = new JButton("Actualizar Datos");
        btnEliminar = new JButton("Eliminar Registro");
        btnSalir = new JButton("Cerrar Sesión");

        // Ubicación de botones (Coordenadas X, Y, Ancho, Alto)
        btnRegistrar.setBounds(100, 30, 200, 40);
        btnConsultar.setBounds(100, 90, 200, 40);
        btnListar.setBounds(100, 150, 200, 40);
        btnActualizar.setBounds(100, 210, 200, 40);
        btnEliminar.setBounds(100, 270, 200, 40);
        btnSalir.setBounds(100, 340, 200, 40);

        // Agregar listeners
        btnRegistrar.addActionListener(this);
        btnConsultar.addActionListener(this);
        btnListar.addActionListener(this);
        btnActualizar.addActionListener(this);
        btnEliminar.addActionListener(this);
        btnSalir.addActionListener(this);

        // Agregar al contenedor
        add(btnRegistrar);
        add(btnConsultar);
        add(btnListar);
        add(btnActualizar);
        add(btnEliminar);
        add(btnSalir);
    }

    public void setCoordinador(Coordinador c) {
        this.c = c;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {
            c.mostrarVentanaRegistro();
        } else if (e.getSource() == btnConsultar) {
            c.mostrarVentanaConsultaIndividual();
        } else if (e.getSource() == btnListar) {
            c.mostrarVentanaConsultarLista();
        } else if (e.getSource() == btnActualizar) {
            c.mostrarVentanaActualizar();
        } else if (e.getSource() == btnEliminar) {
            c.mostrarVentanaEliminar();
        } else if (e.getSource() == btnSalir) {
            this.dispose();
            c.mostrarVentanaLogin();
        }
    }
}