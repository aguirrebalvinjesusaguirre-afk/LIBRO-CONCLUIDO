// Código 29 - Libro: página 125 (paquete original c05.p03)
class Codigo29_Persona {
    String nombre;
    String apellidoPaterno;
    String apellidoMaterno;
    int edad;
    int peso;

    public void imprimirCampos(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Ap. Paterno: " + apellidoPaterno );
        System.out.println("Ap. Materno: " + apellidoMaterno );
        System.out.println("Edad: " + edad );
        System.out.println("Peso: " + peso );
    } // Fin del método imprimirCampos


    // AGREGADO (no está en el libro): main para poder ejecutar esta clase
    public static void main(String[] args) {
        Codigo29_Persona p = new Codigo29_Persona();
        p.nombre = "Alex";
        p.apellidoPaterno = "Torres";
        p.apellidoMaterno = "Flores";
        p.edad = 20;
        p.peso = 56;
        p.imprimirCampos();
    }
} // Fin de la clase Persona
