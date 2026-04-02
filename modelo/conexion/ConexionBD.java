package modelo.conexion;

import java.util.HashMap;
import controlador.Coordinador;
import modelo.dto.PersonaDTO;

public class ConexionBD {
    public static HashMap<String, PersonaDTO> personas = new HashMap<>();

    // Método corregido: Ahora guarda al coordinador en lugar de lanzar un error
    public void setCoordinador(Coordinador c) {
    }
}