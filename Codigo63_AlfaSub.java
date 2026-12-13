

public class Codigo63_AlfaSub extends Codigo65_Alfa {
    public Codigo63_AlfaSub() {
        Codigo65_Alfa alfa = new Codigo65_Alfa();
        alfa.campoPublic = 0;

        campoPublic = 0;
        campoProtected = 0;    }

    public static void main(String[] args) {
        new Codigo63_AlfaSub();
        System.out.println("AlfaSub creada correctamente");
    }
}

