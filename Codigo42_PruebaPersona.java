

class Codigo42_PruebaPersona {
    public static void main(String[] args) {
        Codigo41_Persona persona = new Codigo41_Persona();

        System.out.println(persona.getNombre());
        System.out.println(persona.getEdad());

        persona.setNombre( "Alex" );
        persona.setEdad( 20 );

        persona.imprimirCampos();

    } 
} 


