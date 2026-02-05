package Tarea_1_Marcos_Monzón;

//Marcos_Monzón_Programacion_III

public class Ejercicio1 {

    // Método principal del programa
    public static void main(String[] args) {

        // Ciclo para crear 4 hilos
        for (int i = 1; i <= 4; i++) {

            // Nombre del hilo
            String nombreHilo = "Hilo-" + i;

            // Creación del hilo usando Runnable
            Thread hilo = new Thread(() -> {

                // Ciclo de 1 a 100
                for (int j = 1; j <= 100; j++) {

                    // Imprime el nombre del hilo y la iteración actual
                    System.out.println(nombreHilo + " - Iteración: " + j);

                    try {
                        // Pausa de 150 milisegundos
                        Thread.sleep(150);
                    } catch (InterruptedException e) {
                        // Manejo de interrupción del hilo
                        System.out.println(nombreHilo + " fue interrumpido");
                    }
                }

            });

            // Inicia la ejecución del hilo
            hilo.start();
        }
    }
}
