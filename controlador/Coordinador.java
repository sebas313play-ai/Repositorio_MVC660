package controlador;

import java.util.ArrayList;
import modelo.Procesos;
import modelo.dao.PersonaDAO;
import modelo.dto.PersonaDTO;
import modelo.conexion.ConexionBD;
import vista.*;

public class Coordinador {

    private VentanaPrincipal vp;
    private VentanaRegistro vr;
    private VentanaOperaciones vo;
    private VentanaConsultaIndividual vci;
    private VentanaConsultarLista vcl;
    private Procesos procesos;
    private PersonaDAO dao;
    private VentanaActualizar va;
    private VentanaEliminar ve;
    private VentanaLogin vl;

    public void setVentanaPrincipal(VentanaPrincipal vp) {
        this.vp = vp;
    }

    public void setVentanaRegistro(VentanaRegistro vr) {
        this.vr = vr;
    }

    public void setVentanaOperaciones(VentanaOperaciones vo) {
        this.vo = vo;
    }

    public void setVentanaConsultaIndividual(VentanaConsultaIndividual vci) {
        this.vci = vci;
    }

    public void setVentanaConsultarLista(VentanaConsultarLista vcl) {
        this.vcl = vcl;
    }

    public void setProcesos(Procesos procesos) {
        this.procesos = procesos;
    }

    public void setMiPersonaDAO(PersonaDAO dao) {
        this.dao = dao;
    }

    public void setMiConexionBD(ConexionBD conexion) {
    }

    public void mostrarVentanaPrincipal() {
        vp.setVisible(true);
    }

    public void mostrarVentanaRegistro() {
        vr.limpiarFormulario();
        vr.setVisible(true);
    }

    public void mostrarVentanaOperaciones() {
        vo.setVisible(true);
    }

    public void mostrarVentanaConsultaIndividual() {
        vci.setVisible(true);
    }

    public void mostrarVentanaConsultarLista() {
        vcl.consultarListaPersonas();
        vcl.setVisible(true);
    }

    public String consultarDatos(String nombre) {
        return procesos.obtenerDatos(nombre);
    }

    public boolean validarDatoTexto(String v) {
        return procesos.validarNombre(v);
    }

    public boolean validarNumero(String v) {
        return procesos.validarNumero(v);
    }

    public String registrarPersona(PersonaDTO p) {
        return dao.registrarPersona(p);
    }

    public PersonaDTO consultarPersona(String doc) {
        return dao.consultarPersonaPorDocumento(doc);
    }

    public ArrayList<PersonaDTO> consultarListaPersonas() {
        return dao.consultarListaPersonas();
    }

    public void eliminarPersona(String documento) {

        throw new UnsupportedOperationException("Unimplemented method 'eliminarPersona'");
    }

    public void eliminarPersona1(String d) {
        dao.eliminarPersona(d);
    }

    public void setVentanaActualizar(VentanaActualizar va) {
        this.va = va;
    }

    public void setVentanaEliminar(VentanaEliminar ve) {
        this.ve = ve;
    }

    public void setVentanaLogin(VentanaLogin vl) {
        this.vl = vl;
    }

    public void mostrarVentanaActualizar() {
        va.setVisible(true);
    }

    public void mostrarVentanaEliminar() {
        ve.setVisible(true);
    }

    public void mostrarVentanaLogin() {
        vl.setVisible(true);
    }

    public String eliminarPersona11(String doc) {
        return dao.eliminarPersona(doc);
    }
}