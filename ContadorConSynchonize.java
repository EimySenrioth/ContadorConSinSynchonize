// Contadores con join y synchronized
// author Francisco Oliva //

// Elimina el paquete para evitar error de compilación si el archivo no está en carpeta de paquete

public class ContadorConSynchonize {
    private static int cont = 0;

    public static synchronized void incrementar() { //2
        ++cont;
    }

    // Genera Dos hilos contadores y toman una misma variable
    public static void procesar() throws InterruptedException {
        Thread T1 = new Thread(new Runnable() { // Inner Class
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException ex) {
                        // ignorar
                    }
                    incrementar(); //2
                }
            }
        });

        Thread T2 = new Thread(new Runnable() { // Inner Class
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    // System.out.println("T2 = " + cont);
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException ex) {
                        // ignorar
                    }
                    incrementar(); //2
                }
            }
        });

        T1.start(); // Iniciar hilo1
        T2.start(); // Iniciar hilo2

        while (T1.isAlive() || T2.isAlive()) {
            // Esperar
        }

        System.out.println("Contador final: " + cont);
    }

    public static void main(String[] args) throws InterruptedException {
        procesar();
        // Ya se imprime en procesar()
    }
}