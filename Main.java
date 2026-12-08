import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ejecutarPruebasRapidas();

        Scanner scanner = new Scanner(System.in);
        ListaReproduccion playlist = new ListaReproduccion();
        int opcion;

        do {
            System.out.println("\n===== PLAYLIST =====");
            System.out.println("1. Agregar canción al inicio");
            System.out.println("2. Agregar canción al final");
            System.out.println("3. Insertar después de una canción");
            System.out.println("4. Mostrar playlist");
            System.out.println("5. Buscar canción");
            System.out.println("6. Eliminar canción");
            System.out.println("7. Mostrar duración total");
            System.out.println("8. Reproducir siguiente");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Por favor, ingrese un número válido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> {
                    Cancion c = pedirDatosCancion(scanner);
                    playlist.agregarAlInicio(c);
                    System.out.println("Canción agregada al inicio.");
                }
                case 2 -> {
                    Cancion c = pedirDatosCancion(scanner);
                    playlist.agregarAlFinal(c);
                    System.out.println("Canción agregada al final.");
                }
                case 3 -> {
                    System.out.print("Título de la canción de referencia: ");
                    String ref = scanner.nextLine();
                    Cancion c = pedirDatosCancion(scanner);
                    if (playlist.insertarDespuesDe(ref, c)) {
                        System.out.println("Canción insertada después de \"" + ref + "\".");
                    } else {
                        System.out.println("No se encontró la canción de referencia.");
                    }
                }
                case 4 -> playlist.mostrarPlaylist();
                case 5 -> {
                    System.out.print("Ingrese título o artista a buscar: ");
                    String criterio = scanner.nextLine();
                    playlist.buscarCancion(criterio);
                }
                case 6 -> {
                    System.out.println("Eliminar por: 1) ID  |  2) Título");
                    System.out.print("Elija tipo: ");
                    while (!scanner.hasNextInt()) {
                        System.out.print("Ingrese 1 o 2: ");
                        scanner.next();
                    }
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    boolean eliminada = false;
                    if (tipo == 1) {
                        System.out.print("Ingrese el ID: ");
                        while (!scanner.hasNextInt()) {
                            System.out.print("Ingrese un ID numérico válido: ");
                            scanner.next();
                        }
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        eliminada = playlist.eliminarPorId(id);
                    } else if (tipo == 2) {
                        System.out.print("Ingrese el título: ");
                        String titulo = scanner.nextLine();
                        eliminada = playlist.eliminarPorTitulo(titulo);
                    } else {
                        System.out.println("Tipo de eliminación no válido.");
                    }
                    System.out.println(eliminada ? "Canción eliminada." : "No se pudo eliminar (no encontrada o lista vacía).");
                }
                case 7 -> {
                    int total = playlist.calcularDuracionTotal();
                    System.out.println("Duración total de la playlist: " + total + " segundos");
                }
                case 8 -> playlist.reproducirSiguiente();
                case 9 -> System.out.println("Saliendo del gestor de playlist...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 9);

        scanner.close();
    }

    private static Cancion pedirDatosCancion(Scanner scanner) {
        System.out.print("ID: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Ingrese un ID numérico válido: ");
            scanner.next();
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Artista: ");
        String artista = scanner.nextLine();

        System.out.print("Duración (en segundos): ");
        while (!scanner.hasNextInt()) {
            System.out.print("Ingrese una duración numérica en segundos: ");
            scanner.next();
        }
        int duracion = scanner.nextInt();
        scanner.nextLine();

        return new Cancion(id, titulo, artista, duracion);
    }

    private static void ejecutarPruebasRapidas() {
        System.out.println("================ CASOS DE PRUEBA ================");
        ListaReproduccion lista = new ListaReproduccion();

        // CP-01: Eliminar en lista vacía
        System.out.println("CP-01 | Eliminar en lista vacía: " + !lista.eliminarPorId(1));

        // CP-02: Inserción al inicio y al final
        lista.agregarAlInicio(new Cancion(1, "los lujos del r", "Enigma Norteño", 235));
        lista.agregarAlFinal(new Cancion(2, "El afro", "Legado 7", 151));
        lista.agregarAlFinal(new Cancion(3, "Esta noche", "Aleman", 180));
        System.out.println("CP-02 | Inserción al inicio y final completada.");

        // CP-03: Inserción entre nodos
        boolean cp03 = lista.insertarDespuesDe("El afro", new Cancion(4, "Los lujos del r", "Enigma Norteño", 235));
        System.out.println("CP-03 | Inserción después de 'El afro': " + cp03);
        lista.mostrarPlaylist();

        // CP-04: Duración total acumulada
        System.out.println("\nCP-04 | Duración total: " + lista.calcularDuracionTotal() + " segundos");

        // CP-05: Búsqueda por artista
        System.out.println("\nCP-05 | Búsqueda por 'Legado 7':");
        lista.buscarCancion("legado 7");

        // CP-06: Simulación de siguiente canción
        System.out.println("\nCP-06 | Simulación de reproducción:");
        lista.reproducirSiguiente();

        // CP-07 a CP-10: Eliminaciones y casos borde
        System.out.println("\nCP-07 | Eliminar cabeza (ID 1): " + lista.eliminarPorId(1));
        System.out.println("CP-08 | Eliminar intermedio ('esta noche'): " + lista.eliminarPorTitulo("los lujos del r"));
        System.out.println("CP-09 | Eliminar cola (ID 3): " + lista.eliminarPorId(3));
        System.out.println("CP-10 | Eliminar único elemento (ID 2): " + lista.eliminarPorId(2));
        System.out.println("¿Playlist vacía al finalizar?: " + lista.estaVacia());
        System.out.println("=================================================\n");
    }
}