


public class Codigo59_Persona {
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    public Codigo59_Persona() {
        nombre = "";
        apellidoPaterno = "";
        apellidoMaterno = "";
    }
    public String getNombre() { return nombre; }
    public void setNombre(String pNombre) 
    { nombre = pNombre; }
    public String getApellidoPaterno() 
    { return apellidoPaterno; }
    public void setApellidoPaterno
    (String pApellidoPaterno) 
    { apellidoPaterno = pApellidoPaterno; }
    public String getApellidoMaterno() 
    { return apellidoMaterno; }
    public void setApellidoMaterno
    (String pApellidoMaterno)
     { apellidoMaterno = pApellidoMaterno; }
    public void imprimirCampos() {
        System.out.println("Persona:" +
            "\n\tnombre = " + nombre +
            "\n\tapellidoPaterno = " + apellidoPaterno +
            "\n\tapellidoMaterno = " + apellidoMaterno);
    }
    public static void main(String[] args) {
        Codigo59_Persona p = new Codigo59_Persona();
        p.setNombre("Alex");
        p.setApellidoPaterno("Torres");
        p.setApellidoMaterno("Flores");
        p.imprimirCampos();
    }
}
