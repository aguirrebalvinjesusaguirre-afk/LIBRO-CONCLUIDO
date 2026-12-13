

public class Codigo52_PruebaClaseB {
    public static void main(String[] args) {
        Codigo51_ClaseB obj1 = new Codigo51_ClaseB();
        Codigo51_ClaseB obj2 = new Codigo51_ClaseB();
        System.out.println("obj1: " + obj1.campoStatic);
        System.out.println("obj2: " + obj2.campoStatic);
        System.out.println
        ("ClaseB: " + Codigo51_ClaseB.campoStatic +"\n");
        obj1.campoStatic = 10;
        System.out.println("obj1: " + obj1.campoStatic);
        System.out.println("obj2: " + obj2.campoStatic);
        System.out.println
        ("ClaseB: " + Codigo51_ClaseB.campoStatic +"\n");
        obj2.campoStatic = 200;
        System.out.println("obj1: " + obj1.campoStatic);
        System.out.println("obj2: " + obj2.campoStatic);
        System.out.println("ClaseB: " + Codigo51_ClaseB.campoStatic +"\n");
        Codigo51_ClaseB.campoStatic = 3000;
        System.out.println("obj1: " + obj1.campoStatic);
        System.out.println("obj2: " + obj2.campoStatic);
        System.out.println
        ("ClaseB: " + Codigo51_ClaseB.campoStatic +"\n");

    } 
} 


