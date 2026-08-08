package edu.umg.programacion1.examen2.seriea;

// Clase base
class Vehiculo {
    public void moverse() {
        System.out.println("El vehículo se mueve de forma genérica.");
    }
}

public class Pregunta05Override extends Vehiculo {

    // TODO: Sobreescribir el método moverse con @Override
    @Override
    public void moverse() {
        System.out.println("El automóvil se mueve sobre sus 4 llantas a gran velocidad.");
    }

    /*
     * CONCEPTO:
     * La sobreescritura permite a una clase hija modificar o reemplazar el
     * comportamiento de un método que heredó del padre. La etiqueta '@Override'
     * le avisa al compilador de Java que nuestra intención es sobrescribir,
     * ayudando a prevenir errores si escribimos mal el nombre del método.
     */
}
