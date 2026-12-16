import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ListaReproduccion playlist = new ListaReproduccion();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n================ GESTOR DE PLAYLIST MUSICAL ================");
            System.out.println("1. Insertar al inicio (Reproducir siguiente)");
            System.out.println("2. Insertar al final (Agregar a la cola)");
            System.out.println("3. Insertar después de una canción (por ID)");
            System.out.println("4. Buscar canción (por título o artista)");
            System.out.println("5. Eliminar canción (por ID o título)");
            System.out.println("6. Avanzar a la siguiente canción");
            System.out.println("7. Ver playlist y duración total acumulada");
            System.out.println("8. Ejecutar batería de casos de prueba (verificación)");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingresa un número válido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar salto de línea

            switch (opcion) {
                case 1 -> {
                    Cancion c = leerCancion(scanner);
                    playlist.insertarAlInicio(c);
                    System.out.println("Agregada al inicio: " + c);
                }
                case 2 -> {
                    Cancion c = leerCancion(scanner);
                    playlist.insertarAlFinal(c);
                    System.out.println("Agregada a la cola: " + c);
                }
                case 3 -> {
                    System.out.print("ID de la canción de referencia: ");
                    int idRef = scanner.nextInt();
                    scanner.nextLine();
                    Cancion c = leerCancion(scanner);
                    if (playlist.insertarDespuesDeId(idRef, c)) {
                        System.out.println("Insertada después del ID " + idRef);
                    } else {
                        System.out.println("No se encontró una canción con ID " + idRef);
                    }
                }
                case 4 -> {
                    System.out.print("Ingresa título o artista a buscar: ");
                    String criterio = scanner.nextLine();
                    List<String> hallazgos = playlist.buscar(criterio);
                    if (hallazgos.isEmpty()) {
                        System.out.println("Sin coincidencias para: " + criterio);
                    } else {
                        hallazgos.forEach(System.out::println);
                    }
                }
                case 5 -> {
                    System.out.print("Eliminar por (1) ID o (2) Título: ");
                    int modo = scanner.nextInt();
                    scanner.nextLine();
                    boolean eliminada = false;
                    if (modo == 1) {
                        System.out.print("ID a eliminar: ");
                        int idElim = scanner.nextInt();
                        scanner.nextLine();
                        eliminada = playlist.eliminarPorId(idElim);
                    } else if (modo == 2) {
                        System.out.print("Título exacto a eliminar: ");
                        String titElim = scanner.nextLine();
                        eliminada = playlist.eliminarPorTitulo(titElim);
                    }
                    System.out.println(eliminada ? "Canción eliminada correctamente." : "No se pudo eliminar (no encontrada o lista vacía).");
                }
                case 6 -> {
                    Cancion sig = playlist.avanzarSiguiente();
                    System.out.println(sig != null ? "Reproduciendo ahora: " + sig : "La playlist está vacía.");
                }
                case 7 -> playlist.mostrarPlaylist();
                case 8 -> ejecutarCasosDePrueba();
                case 0 -> System.out.println("Saliendo del gestor...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static Cancion leerCancion(Scanner scanner) {
        System.out.print("ID (entero): ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Artista: ");
        String artista = scanner.nextLine();
        System.out.print("Duración en segundos: ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        return new Cancion(id, titulo, artista, duracion);
    }

    private static void ejecutarCasosDePrueba() {
        System.out.println("\n--- EJECUTANDO CASOS DE PRUEBA ---");
        ListaReproduccion test = new ListaReproduccion();

        // Caso borde 1: lista vacía
        System.out.println("CP1 (Lista vacía - eliminar): " + test.eliminarPorId(1));
        System.out.println("CP1 (Lista vacía - avanzar): " + test.avanzarSiguiente());

        // Caso borde 2: único elemento y eliminación de ese único elemento
        test.insertarAlFinal(new Cancion(10, "Solitude", "M83", 236));
        test.mostrarPlaylist();
        System.out.println("CP2 (Eliminar único elemento): " + test.eliminarPorId(10));
        System.out.println("¿Quedó vacía?: " + test.estaVacia());

        // Inserciones inicio, final e intermedias
        test.insertarAlFinal(new Cancion(1, "Midnight City", "M83", 243));
        test.insertarAlFinal(new Cancion(2, "Starboy", "The Weeknd", 230));
        test.insertarAlInicio(new Cancion(3, "Intro", "The xx", 127));
        test.insertarDespuesDeId(1, new Cancion(4, "Holocene", "Bon Iver", 337));
        test.mostrarPlaylist();

        // Búsqueda por artista y título
        System.out.println("CP4 (Buscar 'M83'): " + test.buscar("M83"));
        System.out.println("CP4 (Buscar 'Starboy'): " + test.buscar("Starboy"));

        // Eliminación de cabeza y cola
        System.out.println("CP5 (Eliminar cabeza ID 3): " + test.eliminarPorId(3));
        System.out.println("CP5 (Eliminar cola ID 2): " + test.eliminarPorId(2));
        test.mostrarPlaylist();

        // Avance de reproducción y duración acumulada
        System.out.println("CP6 (Siguiente): " + test.avanzarSiguiente());
        System.out.println("CP6 (Siguiente): " + test.avanzarSiguiente());
        System.out.println("CP6 (Duración total seg): " + test.calcularDuracionTotalSegundos());
    }
}