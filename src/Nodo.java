public class Nodo {
    private Cancion dato;
    private Nodo siguiente;

    public Nodo(Cancion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Cancion getDato() {
        return dato;
    }

    public void setDato(Cancion dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}