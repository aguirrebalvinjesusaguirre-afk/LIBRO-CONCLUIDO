// Código 30 - Libro: página 125 (paquete original c05.p03)
class Codigo30_PruebaPersona {
    public static void main(String[] args) {
        // Creación de objetos de tipo Persona
        Codigo29_Persona persona1 = new Codigo29_Persona();
        Codigo29_Persona persona2 = new Codigo29_Persona();
        Codigo29_Persona persona3 = new Codigo29_Persona();

        // Asignación de valores
        persona1.nombre = "Alex";
        persona1.apellidoPaterno = "Torres";
        persona1.apellidoMaterno = "Flores";
        persona1.edad = 21;
        persona1.peso = 56;

        persona2.nombre = "Beto";
        persona2.apellidoPaterno = "Aguirre";
        persona2.apellidoMaterno = "Cruz";
        persona2.edad = 20;
        persona2.peso = 61;

        persona3.nombre = "Carla";
        persona3.apellidoPaterno = "Reyes";
        persona3.apellidoMaterno = "Uscanga";
        persona3.edad = 19;
        persona3.peso = 58;

        // Impresión en pantalla
        persona1.imprimirCampos();
        System.out.println();

        persona2.imprimirCampos();
        System.out.println();

        persona3.imprimirCampos();

    } // Fin del método main
} // Fin de la clase PruebaPersona
