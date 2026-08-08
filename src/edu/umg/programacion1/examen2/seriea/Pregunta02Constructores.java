package edu.umg.programacion1.examen2.seriea;

public class Pregunta02Constructores {

    private String nombre;
    private int edad;

    // TODO: Implementar el constructor principal con todos los parámetros
    public Pregunta02Constructores(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // TODO: Implementar un constructor secundario usando this(...)
    public Pregunta02Constructores(String nombre) {
        // Llamamos al constructor principal pasándole el nombre y una edad por defecto (ej. 18)
        this(nombre, 18);
    }

    // Getters para poder probar la clase si fuera necesario
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    /*
     * CONCEPTO:
     * Los constructores inicializan los objetos. Al usar 'this(...)', permitimos que un
     * constructor llame a otro dentro de la misma clase. Esto es una buena práctica porque
     * evita la duplicación de código y centraliza la inicialización de los atributos
     * en un único constructor principal (el que recibe todos los parámetros).
     */
}
