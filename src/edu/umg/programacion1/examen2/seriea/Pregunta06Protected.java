package edu.umg.programacion1.examen2.seriea;

// Clase base (Padre)
class Dispositivo {
    // TODO: Declarar atributo protected
    protected String marca = "Genérica";
}

public class Pregunta06Protected extends Dispositivo {

    public void mostrarMarca() {
        // TODO: Acceder al atributo protected directamente
        // Al ser protected, podemos usar 'marca' sin necesidad de un getMarca()
        System.out.println("La marca del dispositivo es: " + marca);
    }

    /*
     * CONCEPTO:
     * El modificador de acceso 'protected' permite que un atributo o método sea visible
     * dentro de su misma clase, en el mismo paquete, y muy importante, en todas sus
     * subclases (herencia). Esto facilita que las clases hijas accedan directamente a
     * los datos de su padre sin necesidad de usar métodos getters.
     */
}