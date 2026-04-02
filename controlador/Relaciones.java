package controlador;

import modelo.Procesos;
import modelo.conexion.ConexionBD;
import modelo.dao.PersonaDAO;
import vista.*;

public class Relaciones {

    public Relaciones() {

        VentanaPrincipal vp = new VentanaPrincipal();
        VentanaRegistro vr = new VentanaRegistro(vp, true);
        VentanaOperaciones vo = new VentanaOperaciones(vr, true);
        VentanaConsultaIndividual vci = new VentanaConsultaIndividual(vp, true);
        VentanaConsultarLista vcl = new VentanaConsultarLista(vp, true);
        VentanaActualizar va = new VentanaActualizar(vp, true);
        VentanaEliminar ve = new VentanaEliminar(vp, true);
        VentanaLogin vl = new VentanaLogin();

        Procesos procesos = new Procesos();
        PersonaDAO dao = new PersonaDAO();
        ConexionBD conexion = new ConexionBD();
        Coordinador c = new Coordinador();

        vp.setCoordinador(c);
        vr.setCoordinador(c);
        vo.setCoordinador(c);
        vci.setCoordinador(c);
        vcl.setCoordinador(c);
        va.setCoordinador(c);
        ve.setCoordinador(c);
        vl.setCoordinador(c);

        procesos.setCoordinador(c);
        dao.setCoordinador(c);
        conexion.setCoordinador(c);

        c.setVentanaPrincipal(vp);
        c.setVentanaRegistro(vr);
        c.setVentanaOperaciones(vo);
        c.setVentanaConsultaIndividual(vci);
        c.setVentanaConsultarLista(vcl);
        c.setProcesos(procesos);
        c.setMiPersonaDAO(dao);
        c.setMiConexionBD(conexion);
        c.setVentanaActualizar(va);
        c.setVentanaEliminar(ve);
        c.setVentanaLogin(vl);

        c.mostrarVentanaLogin();
    }
}
