// Código 20 - Libro: página 87
public class Codigo20_InstruccionContinue {
    public static void main(String[] args) {
        for(int numero=1; numero<=10; numero=numero+1){
            if( numero == 7 ){
                continue;
            }
            System.out.print( numero + " " );
        }
    } // Fin del método main
} // Fin de la clase InstruccionContinue
