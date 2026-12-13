

public class Codigo47_Rectangulo {
    private int base;
    private int altura;
    public Codigo47_Rectangulo(){
        base = 1;
        altura = 1;
    } 
    public Codigo47_Rectangulo(int pBase, int pAltura){
        base = pBase;
        altura = pAltura;
    } 
    public void imprimirCampos(){
        System.out.println( "Base: " + base );
        System.out.println( "Altura: "+altura);
        System.out.println();
    } 
    public static void main(String[] args) {
        new Codigo47_Rectangulo().imprimirCampos();
        new Codigo47_Rectangulo(5, 3).imprimirCampos();
    }
} 


