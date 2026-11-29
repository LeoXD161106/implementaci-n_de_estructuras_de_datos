import java.util.ArrayList;

/**
 * Montículo mínimo (min-heap) implementado sobre un ArrayList.
 * La casilla 0 es la cima y contiene siempre la clave más pequeña.
 * Para un nodo en el índice i:
 *   hijo izquierdo = 2i + 1, hijo derecho = 2i + 2, padre = (i - 1) / 2.
 * Se permiten claves duplicadas.
 */
public class MinHeap {

    private ArrayList<Nodo> monticulo;

    public MinHeap() {
        this.monticulo = new ArrayList<>();
    }

    // ---------------------------------------------------------------
    // Métodos esenciales
    // ---------------------------------------------------------------

    /**
     * Crea un nodo con los datos recibidos, lo agrega al final del arreglo
     * y restaura la propiedad del montículo con upHeapify().
     */
    public void insertar(int clave, String dato) {
        monticulo.add(new Nodo(clave, dato));
        upHeapify(monticulo.size() - 1);
    }

    /**
     * Retorna y elimina la cima. Coloca el último elemento en la cima
     * y aplica downHeapify() para restaurar el orden.
     * Retorna null si el montículo está vacío.
     */
    public Nodo eliminarMin() {
        if (estaVacio()) {
            return null;
        }
        Nodo min = monticulo.get(0);
        Nodo ultimo = monticulo.remove(monticulo.size() - 1);
        if (!estaVacio()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return min;
    }

    /**
     * Retorna la cima sin eliminarla (o null si está vacío).
     */
    public Nodo peek() {
        return estaVacio() ? null : monticulo.get(0);
    }

    /**
     * Convierte un arreglo posiblemente desordenado en un montículo válido
     * y reemplaza el contenido anterior del atributo monticulo.
     * Aplica downHeapify() desde el último nodo con hijos hasta la raíz,
     * lo cual es O(n).
     */
    public void heapify(Nodo[] arreglo) {
        monticulo = new ArrayList<>();
        for (Nodo nodo : arreglo) {
            monticulo.add(nodo);
        }
        for (int i = (monticulo.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    // ---------------------------------------------------------------
    // Métodos recursivos de reordenamiento
    // ---------------------------------------------------------------

    /**
     * Sube el nodo en la posición i intercambiándolo con su padre mientras
     * su clave sea menor. Se vuelve a llamar recursivamente sobre el padre.
     */
    private void upHeapify(int i) {
        if (i <= 0) {
            return; // la cima no tiene padre
        }
        int padre = (i - 1) / 2;
        if (monticulo.get(i).getClave() < monticulo.get(padre).getClave()) {
            intercambiar(i, padre);
            upHeapify(padre);
        }
    }

    /**
     * Baja el nodo en la posición i intercambiándolo con su hijo más pequeño
     * mientras alguno de sus hijos tenga una clave menor. Recursivo.
     */
    private void downHeapify(int i) {
        int izquierdo = 2 * i + 1;
        int derecho = 2 * i + 2;
        int menor = i;

        if (izquierdo < monticulo.size()
                && monticulo.get(izquierdo).getClave() < monticulo.get(menor).getClave()) {
            menor = izquierdo;
        }
        if (derecho < monticulo.size()
                && monticulo.get(derecho).getClave() < monticulo.get(menor).getClave()) {
            menor = derecho;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    private void intercambiar(int a, int b) {
        Nodo temporal = monticulo.get(a);
        monticulo.set(a, monticulo.get(b));
        monticulo.set(b, temporal);
    }

    // ---------------------------------------------------------------
    // Utilidades
    // ---------------------------------------------------------------

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int tamano() {
        return monticulo.size();
    }

    /**
     * Texto con el contenido del arreglo y su vista por niveles (como árbol).
     */
    public String mostrar() {
        if (estaVacio()) {
            return "El montículo está vacío.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Arreglo: ").append(monticulo).append("\n");
        sb.append("Por niveles:\n");
        int nivel = 0;
        int inicio = 0;
        while (inicio < monticulo.size()) {
            int fin = Math.min(inicio + (1 << nivel), monticulo.size());
            sb.append("  Nivel ").append(nivel).append(": ");
            for (int i = inicio; i < fin; i++) {
                sb.append(monticulo.get(i)).append(" ");
            }
            sb.append("\n");
            inicio = fin;
            nivel++;
        }
        return sb.toString();
    }
}
