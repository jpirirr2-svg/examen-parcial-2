package edu.umg.programacion1.examen2.serieb;

// 1. CLASE BASE
class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        // Validación: El salario no puede ser negativo
        this.salarioBase = (salarioBase > 0) ? salarioBase : 0;
    }

    public void resumen() {
        System.out.println("Empleado: " + nombre + " | Salario Base: $" + salarioBase);
    }
}

// 2. SUBCLASE (Herencia)
class Vendedor extends Empleado {
    private double comision;

    public Vendedor(String nombre, double salarioBase, double comision) {
        // Uso de super para inicializar lo que hereda del padre
        super(nombre, salarioBase);
        // Validación de la comisión
        this.comision = (comision >= 0) ? comision : 0;
    }

    // Sobreescritura del método
    @Override
    public void resumen() {
        // Uso de super.resumen() para imprimir la parte del padre primero
        super.resumen();
        // Añadimos lo específico del vendedor
        System.out.println("Rol: Vendedor | Comisión: $" + comision + " | Pago Total Estimado: $" + (salarioBase + comision));
    }
}

// 3. CLASE PRINCIPAL CON MAIN
class Problema02HerenciaMain {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE RECURSOS HUMANOS ---");

        System.out.println("\n[Prueba A] Empleado General:");
        Empleado emp1 = new Empleado("Carlos Gomez", 4000.00);
        emp1.resumen();

        System.out.println("\n[Prueba B] Vendedor con comisiones:");
        Vendedor vend1 = new Vendedor("Ana Martinez", 2500.00, 1500.00);
        vend1.resumen();

        System.out.println("\n[Prueba C] Caso límite con datos negativos:");
        // El programa debe convertir estos negativos a 0 automáticamente gracias a la validación
        Vendedor vend2 = new Vendedor("Luis Error", -1000.00, -500.00);
        vend2.resumen();
    }
}
