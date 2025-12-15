// Contadores con join y sin synchronized
// author Francisco Oliva //

// Elimina el paquete para evitar error de compilación si el archivo no está en carpeta de paquete

public class ContadorSinSynchonize {
    private static int cont = 0; // Variable que utilizan los dos hilos

    // Genera los hilos contadores y toman una misma variable
    public static void procesar() {
        ++cont;
    }

    public static void main(String[] args) throws InterruptedException {
        Thread T1 = new Thread(new Runnable() { // Inner Class
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException ex) {
                        System.out.println("Error: " + ex);
                    }
                    procesar();
                    ++cont; //
                }
            }
        });

        Thread T2 = new Thread(new Runnable() { // Inner Class
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException ex) {
                        System.out.println("Error: " + ex);
                    }
                    procesar();
                    ++cont; //
                }
            }
        });

        T1.start(); // Iniciar hilo1
        T2.start(); // Iniciar hilo2

        while (T1.isAlive() || T2.isAlive()) {
            // Esperar a que terminen ambos hilos
        }

        System.out.println("Contador final: " + cont);
    }
}