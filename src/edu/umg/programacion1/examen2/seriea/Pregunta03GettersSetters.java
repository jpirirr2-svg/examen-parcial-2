package edu.umg.programacion1.examen2.seriea;

public class Pregunta03GettersSetters {
    private int calificacion;

    // TODO: Implementar getters
    public int getCalificacion() {
        return calificacion;
    }

    // TODO: Implementar setters con validación
    public void setCalificacion(int calificacion) {
        // Validación: La nota debe estar entre 0 y 100
        if (calificacion >= 0 && calificacion <= 100) {
            this.calificacion = calificacion;
        } else {
            System.out.println("Error: La calificación debe estar en el rango de 0 a 100.");
        }
    }

    /*
     * CONCEPTO:
     * Validar dentro de los métodos setter es clave para el encapsulamiento.
     * Nos permite garantizar que los atributos del objeto no reciban datos sin
     * sentido lógico (como una nota de examen negativa o mayor a 100), protegiendo
     * así la consistencia del programa.
     */
}