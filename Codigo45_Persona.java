


class Codigo45_Persona {
    private String nombre;
    private int edad;
    public Codigo45_Persona(String pNombre, int pEdad){
        nombre = pNombre;
        edad = pEdad;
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
        Codigo45_Persona p = new Codigo45_Persona("Alex", 20);
        p.imprimirCampos();
    }
} 



