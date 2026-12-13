// Código 11 - Libro: página 66
import java.util.Scanner;
public class Codigo11_InstruccionIf {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);

        System.out.print("Ingrese una edad: ");
        int edad = entrada.nextInt();

        if( edad >= 18 ){
            System.out.println("Mayor de edad");
        }
        System.out.println("Adiós!");
    } // Fin del método main
} // Fin de la clase InstruccionIf
