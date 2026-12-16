import java.util.ArrayList;
import java.util.List;

public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int tamanio;

    public ListaReproduccion() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public Cancion getCancionActual() {
        return (actual != null) ? actual.getDato() : null;
    }

    // 3.2 Inserción al inicio ("Reproducir siguiente")
    public void insertarAlInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza = nuevo;
        }
        tamanio++;
    }

    // 3.2 Inserción al final ("Agregar a la cola")
    public void insertarAlFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        tamanio++;
    }

    // 3.2 Inserción después de una canción específica por ID (entre nodos o al final)
    public boolean insertarDespuesDeId(int idReferencia, Cancion nuevaCancion) {
        if (estaVacia()) {
            return false;
        }
        Nodo temp = cabeza;
        while (temp != null) {
            if (temp.getDato().getId() == idReferencia) {
                Nodo nuevo = new Nodo(nuevaCancion);
                nuevo.setSiguiente(temp.getSiguiente());
                temp.setSiguiente(nuevo);
                if (temp == cola) {
                    cola = nuevo;
                }
                tamanio++;
                return true;
            }
            temp = temp.getSiguiente();
        }
        return false;
    }

    // 3.2 Inserción en una posición específica (índice base 1)
    public boolean insertarEnPosicion(int posicion, Cancion cancion) {
        if (posicion < 1 || posicion > tamanio + 1) {
            return false;
        }
        if (posicion == 1) {
            insertarAlInicio(cancion);
            return true;
        }
        if (posicion == tamanio + 1) {
            insertarAlFinal(cancion);
            return true;
        }

        Nodo anterior = cabeza;
        for (int i = 1; i < posicion - 1; i++) {
            anterior = anterior.getSiguiente();
        }
        Nodo nuevo = new Nodo(cancion);
        nuevo.setSiguiente(anterior.getSiguiente());
        anterior.setSiguiente(nuevo);
        tamanio++;
        return true;
    }

    // 3.3 Búsqueda por título o artista (devuelve descripciones con posición base 1)
    public List<String> buscar(String criterio) {
        List<String> resultados = new ArrayList<>();
        if (estaVacia() || criterio == null || criterio.isBlank()) {
            return resultados;
        }
        String filtro = criterio.trim().toLowerCase();
        Nodo temp = cabeza;
        int posicion = 1;
        while (temp != null) {
            Cancion c = temp.getDato();
            if (c.getTitulo().toLowerCase().contains(filtro) || c.getArtista().toLowerCase().contains(filtro)) {
                resultados.add(String.format("Posición #%d -> %s", posicion, c.toString()));
            }
            temp = temp.getSiguiente();
            posicion++;
        }
        return resultados;
    }

    // 3.4 Eliminación por ID (cubriendo lista vacía, único elemento, cabeza y cola)
    public boolean eliminarPorId(int id) {
        if (estaVacia()) {
            return false;
        }

        Nodo actualNodo = cabeza;
        Nodo anterior = null;

        while (actualNodo != null && actualNodo.getDato().getId() != id) {
            anterior = actualNodo;
            actualNodo = actualNodo.getSiguiente();
        }

        if (actualNodo == null) {
            return false;
        }

        // Caso 1: Único elemento en la lista
        if (cabeza == cola && actualNodo == cabeza) {
            cabeza = null;
            cola = null;
            actual = null;
        }
        // Caso 2: Eliminar la cabeza
        else if (actualNodo == cabeza) {
            cabeza = cabeza.getSiguiente();
            if (actual == actualNodo) {
                actual = cabeza;
            }
        }
        // Caso 3: Eliminar la cola
        else if (actualNodo == cola) {
            anterior.setSiguiente(null);
            cola = anterior;
            if (actual == actualNodo) {
                actual = cabeza;
            }
        }
        // Caso 4: Eliminar un nodo intermedio
        else {
            anterior.setSiguiente(actualNodo.getSiguiente());
            if (actual == actualNodo) {
                actual = actualNodo.getSiguiente();
            }
        }

        tamanio--;
        return true;
    }

    // 3.4 Eliminación por título (primera coincidencia exacta o parcial insensible a mayúsculas)
    public boolean eliminarPorTitulo(String titulo) {
        if (estaVacia() || titulo == null || titulo.isBlank()) {
            return false;
        }
        String objetivo = titulo.trim().toLowerCase();
        Nodo temp = cabeza;
        while (temp != null) {
            if (temp.getDato().getTitulo().toLowerCase().equals(objetivo)) {
                return eliminarPorId(temp.getDato().getId());
            }
            temp = temp.getSiguiente();
        }
        return false;
    }

    // Simulación: avanzar a la siguiente canción
    public Cancion avanzarSiguiente() {
        if (estaVacia()) {
            actual = null;
            return null;
        }
        if (actual == null || actual.getSiguiente() == null) {
            actual = cabeza;
        } else {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    // Simulación: duración total acumulada en segundos
    public int calcularDuracionTotalSegundos() {
        int total = 0;
        Nodo temp = cabeza;
        while (temp != null) {
            total += temp.getDato().getDuracionSegundos();
            temp = temp.getSiguiente();
        }
        return total;
    }

    public String obtenerDuracionTotalFormateada() {
        int totalSeg = calcularDuracionTotalSegundos();
        int horas = totalSeg / 3600;
        int minutos = (totalSeg % 3600) / 60;
        int segundos = totalSeg % 60;
        if (horas > 0) {
            return String.format("%d h %02d min %02d s (%d s totales)", horas, minutos, segundos, totalSeg);
        }
        return String.format("%d min %02d s (%d s totales)", minutos, segundos, totalSeg);
    }

    public void mostrarPlaylist() {
        if (estaVacia()) {
            System.out.println("La playlist está vacía.");
            return;
        }
        Nodo temp = cabeza;
        int idx = 1;
        System.out.println("\n--- PLAYLIST ACTUAL (" + tamanio + " canciones) ---");
        while (temp != null) {
            String marcador = (temp == actual) ? " <-- [REPRODUCIENDO / ACTUAL]" : "";
            String extremo = "";
            if (temp == cabeza && temp == cola) extremo = " [CABEZA/COLA]";
            else if (temp == cabeza) extremo = " [CABEZA]";
            else if (temp == cola) extremo = " [COLA]";
            System.out.println(idx + ". " + temp.getDato().toString() + extremo + marcador);
            temp = temp.getSiguiente();
            idx++;
        }
        System.out.println("Duración total acumulada: " + obtenerDuracionTotalFormateada());
    }
}