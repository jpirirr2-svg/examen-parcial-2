package edu.umg.programacion1.examen2.seriea;

// Clase base
class TareaBase {
    public void ejecutar() {
        System.out.println("Ejecutando la configuración inicial de la tarea...");
    }
}

public class Pregunta08SuperMetodo extends TareaBase {

    // TODO: Sobreescribir el método y usar super.metodo()
    @Override
    public void ejecutar() {
        // Llamamos a la lógica original del padre
        super.ejecutar();

        // Añadimos el comportamiento específico de la hija
        System.out.println("Añadiendo pasos adicionales específicos de la subclase...");
    }

    /*
     * CONCEPTO:
     * Llamar a 'super.metodo()' dentro de una sobreescritura sirve para reutilizar
     * el código original de la clase base antes o después de agregar nueva lógica.
     * Esto evita duplicar código y nos permite extender la funcionalidad del
     * método original en lugar de borrarla por completo.
     */
}
