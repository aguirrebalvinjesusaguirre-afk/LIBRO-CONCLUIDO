// Código 37 - Libro: página 141 (paquete original c05.p07)
class Codigo37_Operaciones {

    public void mostrarDatos( int numero ){
        System.out.println( "Parámetros: int" );
    } // Fin del método mostrarDatos

    public void mostrarDatos( String texto ){
        System.out.println( "Parámetros: String");
    } // Fin del método mostrarDatos

    public void mostrarDatos( int numero, String texto){
        System.out.println( "Parámetros: int, String");
    } // Fin del método mostrarDatos

    public void mostrarDatos( String texto, int numero ){
        System.out.println( "Parámetros: String, int" );
    } // Fin del método mostrarDatos


    // AGREGADO (no está en el libro): main para poder ejecutar esta clase
    public static void main(String[] args) {
        Codigo37_Operaciones op = new Codigo37_Operaciones();
        op.mostrarDatos(1);
        op.mostrarDatos("a");
        op.mostrarDatos(1, "a");
        op.mostrarDatos("a", 1);
    }
} // Fin de la clase Operaciones
