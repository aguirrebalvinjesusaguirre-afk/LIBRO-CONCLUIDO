// Código 39 - Libro: página 149 (paquete original c06.p01)
class Codigo39_Persona {
    public String nombre;
    public int edad;

    public void imprimirCampos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println();
    } // Fin del método imprimirCampos


    // AGREGADO (no está en el libro): main para poder ejecutar esta clase
    public static void main(String[] args) {
        Codigo39_Persona p = new Codigo39_Persona();
        p.nombre = "Alex";
        p.edad = 20;
        p.imprimirCampos();
    }
} // Fin de la clase Persona
