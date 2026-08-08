package edu.umg.programacion1.examen2.seriea;

// Clase base
class Persona {
    protected String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }
}

// TODO: Subclase
public class Pregunta10HerenciaSubclase extends Persona {

    private String carnet;

    // TODO: super en constructor
    public Pregunta10HerenciaSubclase(String nombre, String carnet) {
        super(nombre); // Inicializa el nombre heredado de Persona
        this.carnet = carnet; // Inicializa el atributo propio de la subclase
    }

    // TODO: método con datos heredados
    public void mostrarPerfil() {
        // Combinamos datos heredados (nombre) con datos propios (carnet)
        System.out.println("Estudiante: " + nombre + " | Carnet: " + carnet);
    }

    /*
     * CONCEPTO:
     * Una subclase es una extensión especializada de una clase padre.
     * Al usar 'super(...)' en el constructor, garantizamos que el estado base
     * del objeto se forme correctamente. Luego, en sus métodos, la subclase
     * puede interactuar fluidamente tanto con sus propios atributos privados
     * como con los atributos que heredó.
     */
}
