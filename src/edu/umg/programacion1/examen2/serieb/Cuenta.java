package edu.umg.programacion1.examen2.serieb;

// 1. CLASE BASE
class Cuenta {
    protected String numeroCuenta;
    protected double saldo;

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = (saldoInicial > 0) ? saldoInicial : 0; // Validación simple
    }

    // Regla de retiro normal
    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("✅ Retiro exitoso de $" + monto + ". Saldo actual: $" + saldo);
        } else {
            System.out.println("❌ Error: Fondos insuficientes en cuenta regular.");
        }
    }
}

// 2. SUBCLASE CON REGLA DISTINTA (@Override)
class CuentaAhorro extends Cuenta {
    private double saldoMinimoPermitido;

    public CuentaAhorro(String numeroCuenta, double saldoInicial, double saldoMinimoPermitido) {
        super(numeroCuenta, saldoInicial);
        this.saldoMinimoPermitido = saldoMinimoPermitido;
    }

    // Sobreescritura del método para aplicar una regla más estricta
    @Override
    public void retirar(double monto) {
        // Regla distinta: El retiro no puede dejar el saldo por debajo del mínimo permitido
        if (monto > 0 && (saldo - monto) >= saldoMinimoPermitido) {
            saldo -= monto;
            System.out.println("✅ Retiro de ahorro exitoso de $" + monto + ". Saldo actual: $" + saldo);
        } else {
            System.out.println("❌ Error: El retiro viola el saldo mínimo requerido de $" + saldoMinimoPermitido + ".");
        }
    }
}

// 3. CLASE PRINCIPAL CON MAIN
class Problema03CuentaMain {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA BANCARIO ---");

        System.out.println("\n[Prueba A] Cuenta Normal (Saldo 1000):");
        Cuenta cuentaNormal = new Cuenta("C-001", 1000.0);
        cuentaNormal.retirar(800.0); // Debería funcionar y dejar 200

        System.out.println("\n[Prueba B] Cuenta Ahorro (Saldo 1000, Mínimo requerido 500):");
        CuentaAhorro cuentaAhorro = new CuentaAhorro("A-001", 1000.0, 500.0);
        cuentaAhorro.retirar(800.0); // Debería fallar porque el saldo quedaría en 200 (menor a 500)

        System.out.println("\n[Prueba C] Retiro válido en Cuenta Ahorro:");
        cuentaAhorro.retirar(300.0); // Debería funcionar y dejar 700 (mayor al mínimo de 500)
    }
}
