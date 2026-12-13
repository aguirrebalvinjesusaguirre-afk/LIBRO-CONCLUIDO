



public class Codigo65_Alfa {
    public int campoPublic;
    int campoDefault;
    protected int campoProtected;
    private int campoPrivate;

    public Codigo65_Alfa() {
        campoPublic = 0;
        campoDefault = 0;
        campoProtected = 0;
        campoPrivate = 0;
    }

    public static void main(String[] args) {
        Codigo65_Alfa a = new Codigo65_Alfa();
        System.out.println
        ("campoPublic = " + a.campoPublic);
    }
}



