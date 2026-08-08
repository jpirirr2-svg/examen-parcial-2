package edu.umg.programacion1.examen2.seriea;

// Clase base (Padre)
class EmpleadoBase {
    protected String nombre;

    public EmpleadoBase(String nombre) {
        this.nombre = nombre;
    }
}

// TODO: Aplicar herencia con extends
public class Pregunta04HerenciaSuper extends EmpleadoBase {
    private double comision;

    // TODO: Implementar constructor usando super(...) y quitar valores de relleno
    public Pregunta04HerenciaSuper(String nombre, double comision) {
        super(nombre); // Llamada obligatoria al constructor del padre
        this.comision = comision; // Asignación del atributo propio de la clase hija
    }

    /*
     * CONCEPTO:
     * La palabra clave 'extends' crea la relación de herencia. Luego, usamos
     * 'super(...)' dentro del constructor de la clase hija para invocar al
     * constructor de la clase padre. Esto asegura que la parte heredada del
     * objeto (el nombre) se inicialice correctamente antes de añadirle lo nuevo (comisión).
     */
}