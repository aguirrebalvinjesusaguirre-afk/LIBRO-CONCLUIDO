// Código 41 - Libro: página 154 (paquete original c06.p02)
class Codigo41_Persona {
    private String nombre;
    private int edad;

    public void imprimirCampos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println();
    } // Fin del método imprimirCampos

    public String getNombre(){
        return nombre;
    } // Fin del método getNombre

    public void setNombre(String valor){
        nombre = valor;
    } // Fin del método setNombre

    public int getEdad(){
        return edad;
    } // Fin del método getEdad

    public void setEdad(int valor){
        edad = valor;
    } // Fin del método setEdad


    // AGREGADO (no está en el libro): main para poder ejecutar esta clase
    public static void main(String[] args) {
        Codigo41_Persona p = new Codigo41_Persona();
        p.setNombre("Alex");
        p.setEdad(20);
        p.imprimirCampos();
    }
} // Fin de la clase Persona
