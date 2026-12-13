// Código 12 - Libro: página 68
import java.util.Scanner;
public class Codigo12_InstruccionIfElse {
    public static void main(String[] args) { Scanner entrada= new Scanner(System.
        in);

        System.out.print("Ingrese una edad: ");
        int edad = entrada.nextInt();

        if( edad >= 18 ){
            System.out.println("Mayor de edad");
        }else{
            System.out.println("Menor de edad");
        }
        System.out.println("Adiós!");
    } // Fin del método main
} // Fin de la clase InstruccionIfElse
