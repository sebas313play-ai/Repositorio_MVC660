package modelo.dao;

import java.util.ArrayList;
import modelo.conexion.ConexionBD;
import modelo.dto.PersonaDTO;
import controlador.Coordinador;

public class PersonaDAO {

    private Coordinador c;

    public void setCoordinador(Coordinador c) {
        this.c = c;
    }

    public String registrarPersona(PersonaDTO p) {
        if (!ConexionBD.personas.containsKey(p.getDocumento())) {
            ConexionBD.personas.put(p.getDocumento(), p);
            return "ok";
        }
        return "error";
    }

    public PersonaDTO consultarPersonaPorDocumento(String d) {
        return ConexionBD.personas.get(d);
    }

    public ArrayList<PersonaDTO> consultarListaPersonas() {
        return new ArrayList<>(ConexionBD.personas.values());
    }

    public String eliminarPersona(String d) {
        ConexionBD.personas.remove(d);
        return d;
    }

    public String eliminarPersona1(String documento) {
        if (ConexionBD.personas.containsKey(documento)) {
            ConexionBD.personas.remove(documento);
            return "ok";
        }
        return "error";
    }
}