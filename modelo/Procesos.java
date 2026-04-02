package modelo;

import controlador.Coordinador;

public class Procesos {

    private Coordinador c;
    public void setCoordinador(Coordinador c){this.c=c;}

    public String obtenerDatos(String nombre){
        return "Bienvenido " + nombre.toUpperCase();
    }

    public boolean validarNombre(String v){
        return !v.trim().isEmpty() && !v.matches("\\d+");
    }

    public boolean validarNumero(String v){
        try{
            return Double.parseDouble(v) >= 0;
        }catch(Exception e){
            return false;
        }
    }
}
