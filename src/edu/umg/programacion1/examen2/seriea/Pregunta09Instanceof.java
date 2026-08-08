package edu.umg.programacion1.examen2.seriea;

// Clases de apoyo
class Mascota { }
class Gato extends Mascota {
    public void maullar() {
        System.out.println("El gato está maullando.");
    }
}

public class Pregunta09Instanceof {

    public void verificarTipo(Mascota mascotaAleatoria) {
        // TODO: Uso de instanceof y conversión segura (cast)
        if (mascotaAleatoria instanceof Gato) {
            // Conversión segura (downcasting) porque ya verificamos que sí es un Gato
            Gato miGato = (Gato) mascotaAleatoria;
            miGato.maullar(); // Ahora podemos usar métodos exclusivos de Gato
        } else {
            System.out.println("El objeto no es de tipo Gato.");
        }
    }

    /*
     * CONCEPTO:
     * 'instanceof' es un operador que nos permite preguntar si un objeto pertenece
     * a una clase específica en tiempo de ejecución. Es crucial usarlo antes de
     * hacer un "cast" (conversión hacia abajo), ya que nos asegura que la
     * transformación es segura y evita que el programa colapse con errores.
     */
}