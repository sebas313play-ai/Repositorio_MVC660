package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class VentanaConsultarLista extends JDialog {

    private Coordinador c;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JScrollPane scroll;

    public VentanaConsultarLista(JFrame p, boolean m) {
        super(p, m);
        setSize(500, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Lista de Personas Registradas");

        // Definimos las columnas de la tabla
        String[] columnas = { "Documento", "Nombre", "Edad" };
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);

        scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 20, 440, 200);
        add(scroll);
    }

    public void setCoordinador(Coordinador c) {
        this.c = c;
    }

    // Este método se llama desde el Coordinador antes de mostrar la ventana
    public void consultarListaPersonas() {
        // Limpiamos la tabla antes de cargar
        modelo.setRowCount(0);

        ArrayList<PersonaDTO> lista = c.consultarListaPersonas();

        for (PersonaDTO p : lista) {
            Object[] fila = { p.getDocumento(), p.getNombre(), p.getEdad() };
            modelo.addRow(fila);
        }
    }
}