package Tarea_1_Marcos_Monzón;

//Marcos_Monzón_Programacion_III

public class Ejercicio2 {

    // Variable compartida entre todos los hilos
    static int contador = 0;

    // Método principal
    public static void main(String[] args) {

        // Arreglo para almacenar los 5 hilos
        Thread[] hilos = new Thread[5];

        // Ciclo para crear los hilos
        for (int i = 0; i < 5; i++) {

            // Creación del hilo
            hilos[i] = new Thread(() -> {

                // Cada hilo incrementa la variable 2000 veces
                for (int j = 0; j < 2000; j++) {

                    // Incremento SIN sincronización
                    contador++;
                }
            });

            // Inicia el hilo
            hilos[i].start();
        }

        // Espera a que todos los hilos terminen
        for (int i = 0; i < 5; i++) {
            try {
                hilos[i].join(); // Espera a que el hilo finalice
            } catch (InterruptedException e) {
                // Manejo de error si el hilo es interrumpido
                System.out.println("Error al esperar hilo");
            }
        }

        // Muestra el valor final del contador
        System.out.println("Valor final del contador: " + contador);
    }
}
