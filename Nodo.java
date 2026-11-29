/**
 * Representa un nodo del montículo mínimo.
 * Cada nodo tiene una clave numérica (la prioridad que ordena el montículo)
 * y un dato asociado (por ejemplo, el nombre de una tarea).
 */
public class Nodo {

    private int clave;
    private String dato;

    public Nodo(int clave, String dato) {
        this.clave = clave;
        this.dato = dato;
    }

    public int getClave() {
        return clave;
    }

    public String getDato() {
        return dato;
    }

    @Override
    public String toString() {
        return "[" + clave + ": " + dato + "]";
    }
}
