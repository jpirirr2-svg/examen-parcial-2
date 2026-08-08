package edu.umg.programacion1.examen2.seriea;

public class Pregunta01Encapsulamiento {

    // TODO: Declarar atributos privados
    private String nombre;
    private double precio;

    public Pregunta01Encapsulamiento(String nombre, double precio) {
        this.nombre = nombre;
        // Usamos el setter directamente en el constructor para asegurar que la validación aplique siempre
        setPrecio(precio);
    }

    // TODO: Implementar getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // TODO: Implementar setters con validación
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        // Validación: El precio no puede ser un valor negativo
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio no puede ser negativo.");
            this.precio = 0; // Asignamos un valor seguro por defecto
        }
    }

    /*
     * CONCEPTO:
     * El encapsulamiento consiste en ocultar el estado interno de un objeto marcando sus
     * atributos como 'private'. Para interactuar con estos datos desde el exterior, se
     * exponen métodos controlados (getters y setters). Esto es crucial porque nos permite
     * incluir reglas de validación (como evitar que un precio sea negativo) protegiendo
     * la integridad y seguridad de la información.
     */
}
