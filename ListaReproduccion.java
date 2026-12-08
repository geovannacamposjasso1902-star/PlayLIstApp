public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;

    public ListaReproduccion() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    // 1. Agregar canción al inicio
    public void agregarAlInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }
    }

    // 2. Agregar canción al final
    public void agregarAlFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
    }

    // 3. Insertar después de una canción específica (por título)
    public boolean insertarDespuesDe(String tituloReferencia, Cancion nuevaCancion) {
        if (estaVacia()) {
            return false;
        }

        Nodo aux = cabeza;
        while (aux != null && !aux.cancion.getTitulo().equalsIgnoreCase(tituloReferencia)) {
            aux = aux.siguiente;
        }

        if (aux == null) {
            return false;
        }

        Nodo nuevo = new Nodo(nuevaCancion);
        nuevo.siguiente = aux.siguiente;
        aux.siguiente = nuevo;

        if (aux == cola) {
            cola = nuevo;
        }
        return true;
    }

    // 4. Mostrar playlist
    public void mostrarPlaylist() {
        if (estaVacia()) {
            System.out.println("La playlist está vacía.");
            return;
        }

        System.out.println("\n--- PLAYLIST ACTUAL ---");
        Nodo aux = cabeza;
        int posicion = 1;
        while (aux != null) {
            String marca = (aux == actual) ? "  [Reproduciendo / Actual]" : "";
            System.out.println(posicion + ". " + aux.cancion + marca);
            aux = aux.siguiente;
            posicion++;
        }
    }

    // 5. Buscar canción por título o artista mostrando posición
    public void buscarCancion(String criterio) {
        if (estaVacia()) {
            System.out.println("La playlist está vacía.");
            return;
        }

        Nodo aux = cabeza;
        int posicion = 1;
        boolean encontrada = false;

        while (aux != null) {
            boolean coincideTitulo = aux.cancion.getTitulo().toLowerCase().contains(criterio.toLowerCase());
            boolean coincideArtista = aux.cancion.getArtista().toLowerCase().contains(criterio.toLowerCase());

            if (coincideTitulo || coincideArtista) {
                System.out.println("Canción encontrada en posición " + posicion);
                System.out.println("Título: " + aux.cancion.getTitulo());
                System.out.println("Artista: " + aux.cancion.getArtista());
                System.out.println("-----------------------------");
                encontrada = true;
            }
            aux = aux.siguiente;
            posicion++;
        }

        if (!encontrada) {
            System.out.println("No se encontraron coincidencias para: " + criterio);
        }
    }

    // 6a. Eliminar por ID (lista vacía, único elemento, cabeza, cola, intermedio)
    public boolean eliminarPorId(int id) {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola && cabeza.cancion.getId() == id) {
            cabeza = null;
            cola = null;
            actual = null;
            return true;
        }

        if (cabeza.cancion.getId() == id) {
            if (actual == cabeza) {
                actual = cabeza.siguiente;
            }
            cabeza = cabeza.siguiente;
            return true;
        }

        Nodo anterior = cabeza;
        while (anterior.siguiente != null && anterior.siguiente.cancion.getId() != id) {
            anterior = anterior.siguiente;
        }

        if (anterior.siguiente == null) {
            return false;
        }

        Nodo objetivo = anterior.siguiente;
        if (actual == objetivo) {
            actual = (objetivo.siguiente != null) ? objetivo.siguiente : cabeza;
        }

        anterior.siguiente = objetivo.siguiente;

        if (objetivo == cola) {
            cola = anterior;
        }

        return true;
    }

    // 6b. Eliminar por título
    public boolean eliminarPorTitulo(String titulo) {
        if (estaVacia()) {
            return false;
        }

        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.cancion.getTitulo().equalsIgnoreCase(titulo)) {
                return eliminarPorId(aux.cancion.getId());
            }
            aux = aux.siguiente;
        }
        return false;
    }

    // 7. Calcular duración total en segundos
    public int calcularDuracionTotal() {
        int total = 0;
        Nodo aux = cabeza;
        while (aux != null) {
            total += aux.cancion.getDuracionSegundos();
            aux = aux.siguiente;
        }
        return total;
    }

    // 8. Simulación: avanzar a la siguiente canción
    public void reproducirSiguiente() {
        if (estaVacia()) {
            System.out.println("No hay canciones en la playlist.");
            return;
        }

        if (actual == null) {
            actual = cabeza;
        }
        System.out.println("▶ Reproduciendo: " + actual.cancion.getArtista() + " - " + actual.cancion.getTitulo());

        System.out.println("Siguiente...");
        if (actual.siguiente != null) {
            actual = actual.siguiente;
        } else {
            actual = cabeza;
        }
        System.out.println("▶ Reproduciendo: " + actual.cancion.getArtista() + " - " + actual.cancion.getTitulo());
    }
}