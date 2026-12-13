// Código 33 - Libro: página 131 (paquete original c05.p05)
class Codigo33_Operaciones {

    public void concatenarTexto(String texto1, String texto2){
        System.out.println( texto1 + " " + texto2 );
    } // Fin del método concatenarTexto

    public void imprimirSuma(int entero1, int entero2){
        int suma = entero1 + entero2;
        System.out.println( "Suma: " + suma );
    } // Fin del método imprimirSuma


    // AGREGADO (no está en el libro): main para poder ejecutar esta clase
    public static void main(String[] args) {
        Codigo33_Operaciones op = new Codigo33_Operaciones();
        op.concatenarTexto("Hola", "mundo");
        op.imprimirSuma(5, 3);
    }
} // Fin de la clase Operaciones
