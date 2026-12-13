// Código 25 - Libro: página 108 (paquete original c05.p01)
class Codigo25_Persona {
    String nombre;
    String apellidoPaterno;
    String apellidoMaterno;
    int edad;
    int peso;

    // AGREGADO (no está en el libro): main para poder ejecutar esta clase
    public static void main(String[] args) {
        Codigo25_Persona p = new Codigo25_Persona();
        p.nombre = "Alex";
        p.apellidoPaterno = "Torres";
        p.apellidoMaterno = "Flores";
        p.edad = 20;
        p.peso = 56;
        System.out.println(p.nombre + " " + p.apellidoPaterno + " " + p.apellidoMaterno);
        System.out.println("Edad: " + p.edad + ", Peso: " + p.peso);
    }
} // Fin de la clase Persona
