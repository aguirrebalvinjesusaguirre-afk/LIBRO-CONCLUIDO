

class Codigo43_Persona {
    private String nombre;
    private int edad;
    public Codigo43_Persona(){
        nombre = "(Sin nombre)";
        edad = 0;
    } 
    public void imprimirCampos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println();
    } 
    public String getNombre(){
        return nombre;
    } 
    public void setNombre(String valor){
        nombre = valor;
    } 
    public int getEdad(){
        return edad;
    }
    public void setEdad(int valor){
        edad = valor;
    } 
    public static void main(String[] args) {
        Codigo43_Persona p = new Codigo43_Persona();
        p.imprimirCampos();
        p.setNombre("Alex");
        p.setEdad(20);
        p.imprimirCampos();
    }
} 
