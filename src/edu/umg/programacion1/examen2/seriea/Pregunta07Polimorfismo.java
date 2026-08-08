package edu.umg.programacion1.examen2.seriea;

// TODO: Crear jerarquía de clases
class Figura {
    public double area() {
        return 0.0;
    }
}

class Rectangulo extends Figura {
    private double base = 5.0;
    private double altura = 10.0;

    @Override
    public double area() {
        return base * altura;
    }
}

public class Pregunta07Polimorfismo {

    public void demostrarPolimorfismo() {
        // TODO: Referencia de Figura, objeto Rectangulo; uso de area()
        Figura miFigura = new Rectangulo();

        // Java ejecuta el área del Rectángulo gracias al enlace dinámico
        System.out.println("Área calculada: " + miFigura.area());
    }

    /*
     * CONCEPTO:
     * El polimorfismo nos permite declarar una variable usando el tipo de la
     * clase Padre (Figura) pero instanciarla con un objeto de la clase Hija (Rectangulo).
     * Al llamar al método area(), el "enlace dinámico" de Java decide en tiempo
     * de ejecución utilizar el método sobreescrito de la clase hija, no el del padre.
     */
}