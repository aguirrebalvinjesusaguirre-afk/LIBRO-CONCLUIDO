// Código 35 - Libro: página 136 (paquete original c05.p06)
class Codigo35_Operaciones {

    public int sumar(int numero1,int numero2) {
        int suma = numero1 + numero2;
        return suma;
    } // Fin del método sumar

    public int restar( int numero1, int numero2){
        return numero1 - numero2;
    } // Fin del método restar

    public int cuadrado( int numero ){
        return numero * numero;
    } // Fin del método cuadrado


    // AGREGADO (no está en el libro): main para poder ejecutar esta clase
    public static void main(String[] args) {
        Codigo35_Operaciones op = new Codigo35_Operaciones();
        System.out.println(op.sumar(5, 3));
        System.out.println(op.restar(5, 3));
        System.out.println(op.cuadrado(4));
    }
} // Fin de la clase Operaciones
