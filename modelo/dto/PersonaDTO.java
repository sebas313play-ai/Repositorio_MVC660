package modelo.dto;

public class PersonaDTO {
    private String documento;
    private String nombre;
    private int edad;

    public String getDocumento(){return documento;}
    public void setDocumento(String d){this.documento=d;}

    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}

    public int getEdad(){return edad;}
    public void setEdad(int e){this.edad=e;}
}
