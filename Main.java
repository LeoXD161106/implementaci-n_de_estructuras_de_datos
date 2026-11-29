import java.util.Scanner;

/**
 * Programa principal: menú de consola para usar el MinHeap.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MinHeap heap = new MinHeap();

    public static void main(String[] args) {
        menu();
        scanner.close();
    }

    /** Menú principal en consola. */
    public static void menu() {
        int opcion;
        do {
            System.out.println("\n===== MONTÍCULO MÍNIMO (MIN-HEAP) =====");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar mínimo (eliminarMin)");
            System.out.println("3. Ver cima (peek)");
            System.out.println("4. Construir montículo desde un arreglo (heapify)");
            System.out.println("5. Mostrar montículo");
            System.out.println("6. Salir");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    insertar();
                    break;
                case 2:
                    Nodo eliminado = heap.eliminarMin();
                    System.out.println(eliminado == null
                            ? "El montículo está vacío."
                            : "Se eliminó el mínimo: " + eliminado);
                    break;
                case 3:
                    Nodo cima = heap.peek();
                    System.out.println(cima == null
                            ? "El montículo está vacío."
                            : "La cima es: " + cima);
                    break;
                case 4:
                    construirDesdeArreglo();
                    break;
                case 5:
                    System.out.println(heap.mostrar());
                    break;
                case 6:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }
        } while (opcion != 6);
    }

    private static void insertar() {
        int clave = leerEntero("Clave (número entero): ");
        System.out.print("Dato (texto): ");
        String dato = scanner.nextLine().trim();
        heap.insertar(clave, dato);
        System.out.println("Insertado: [" + clave + ": " + dato + "]");
    }

    private static void construirDesdeArreglo() {
        int n = leerEntero("¿Cuántos elementos tendrá el arreglo? ");
        if (n <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }
        Nodo[] arreglo = new Nodo[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Elemento " + (i + 1) + ":");
            int clave = leerEntero("  Clave: ");
            System.out.print("  Dato: ");
            String dato = scanner.nextLine().trim();
            arreglo[i] = new Nodo(clave, dato);
        }
        heap.heapify(arreglo);
        System.out.println("Montículo construido (el contenido anterior fue reemplazado).");
        System.out.println(heap.mostrar());
    }

    /** Lee un entero validando la entrada del usuario. */
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida, ingrese un número entero.");
            }
        }
    }
}
