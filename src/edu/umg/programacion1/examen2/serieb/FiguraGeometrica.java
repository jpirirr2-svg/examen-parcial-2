package edu.umg.programacion1.examen2.serieb;

// 1. CLASE BASE
class FiguraGeometrica {
    public double area() {
        return 0.0;
    }
}

// 2. SUBCLASES
class Circulo extends FiguraGeometrica {
    private double radio;

    public Circulo(double radio) {
        this.radio = (radio > 0) ? radio : 0;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio; // Lógica específica del círculo
    }
}

class Cuadrado extends FiguraGeometrica {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = (lado > 0) ? lado : 0;
    }

    @Override
    public double area() {
        return lado * lado; // Lógica específica del cuadrado
    }
}

// 3. CLASE PRINCIPAL CON MAIN (Sin 'public' por default)
class Problema04PolimorfismoMain {
    public static void main(String[] args) {
        System.out.println("--- CÁLCULO DE ÁREAS (POLIMORFISMO PURO) ---");

        // Se crea un arreglo del tipo de la clase Padre (FiguraGeometrica)
        FiguraGeometrica[] misFiguras = new FiguraGeometrica[3];

        // Se llena con objetos de las clases Hijas
        misFiguras[0] = new Circulo(5.0);
        misFiguras[1] = new Cuadrado(4.0);
        misFiguras[2] = new Circulo(2.5);

        System.out.println("\nRecorriendo el arreglo sin usar instanceof:");

        // Recorrido polimórfico: Java decide en tiempo de ejecución qué método area() usar
        for (int i = 0; i < misFiguras.length; i++) {
            System.out.println("Figura " + (i + 1) + " - Área calculada: " + misFiguras[i].area());
        }
    }
}
