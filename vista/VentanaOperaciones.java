package vista;

import javax.swing.*;
import controlador.Coordinador;

public class VentanaOperaciones extends JDialog{

    private Coordinador c;

    public VentanaOperaciones(JDialog p, boolean m){
        super(p,m);
        setSize(200,150);
    }

    public void setCoordinador(Coordinador c){
        this.c=c;
    }
}
