import java.util.Scanner;
import java.util.TreeMap;

public class GestionAutobus {
    private static final int CAPACIDAD_MAXIMA = 40;

    private final TreeMap<Integer, Pasajero> arbolPasajeros;
    private final Scanner scanner;

    public GestionAutobus() {
        this.arbolPasajeros = new TreeMap<>();
        this.scanner = new Scanner(System.in);
    }

    public void visualizarMenu() {
        int opcion;
        do {
            System.out.println("\n=== GESTIÓN DE PASAJEROS DE AUTOBÚS ===");
            System.out.println("Asientos ocupados: " + arbolPasajeros.size() + "/" + CAPACIDAD_MAXIMA);
            System.out.println("1. Agregar pasajero");
            System.out.println("2. Visualizar lista completa de pasajeros");
            System.out.println("3. Visualizar pasajeros adultos mayores (60+ años)");
            System.out.println("4. Salir");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    agregarPasajero();
                    break;
                case 2:
                    visualizarPasajeros();
                    break;
                case 3:
                    visualizarAdultosMayores();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Error: Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 4);
    }

    public void agregarPasajero() {
        if (arbolPasajeros.size() >= CAPACIDAD_MAXIMA) {
            System.out.println("Error: El autobús está lleno. No hay asientos disponibles.");
            return;
        }

        int numeroAsiento = leerEntero("Número de asiento (1-" + CAPACIDAD_MAXIMA + "): ");
        if (numeroAsiento < 1 || numeroAsiento > CAPACIDAD_MAXIMA) {
            System.out.println("Error: El número de asiento debe estar entre 1 y " + CAPACIDAD_MAXIMA + ".");
            return;
        }

        if (arbolPasajeros.containsKey(numeroAsiento)) {
            System.out.println("Error: El asiento #" + numeroAsiento + " ya está ocupado.");
            return;
        }

        System.out.print("Nombre del pasajero: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("Error: El nombre no puede estar vacío.");
            return;
        }

        int edad = leerEntero("Edad del pasajero: ");
        if (edad < 0) {
            System.out.println("Error: La edad no puede ser negativa.");
            return;
        }

        Pasajero nuevoPasajero = new Pasajero(nombre, edad, numeroAsiento);
        arbolPasajeros.put(numeroAsiento, nuevoPasajero);
        System.out.println("Pasajero registrado correctamente en el asiento #" + numeroAsiento + ".");
    }

    public void visualizarPasajeros() {
        if (arbolPasajeros.isEmpty()) {
            System.out.println("No hay pasajeros registrados.");
            return;
        }

        System.out.println("\n--- LISTA COMPLETA DE PASAJEROS (ORDENADA POR ASIENTO) ---");
        for (Pasajero pasajero : arbolPasajeros.values()) {
            System.out.println("Asiento #" + pasajero.getNumeroAsiento() + " - " + pasajero.getNombre());
        }
    }

    public void visualizarAdultosMayores() {
        if (arbolPasajeros.isEmpty()) {
            System.out.println("No hay pasajeros registrados.");
            return;
        }

        System.out.println("\n--- PASAJEROS ADULTOS MAYORES (60+ AÑOS) ---");
        boolean hayAdultosMayores = false;

        for (Pasajero pasajero : arbolPasajeros.values()) {
            if (pasajero.esAdultoMayor()) {
                System.out.println(
                    "Asiento #" + pasajero.getNumeroAsiento()
                    + " - " + pasajero.getNombre()
                    + " (" + pasajero.getEdad() + " años)"
                );
                hayAdultosMayores = true;
            }
        }

        if (!hayAdultosMayores) {
            System.out.println("No hay pasajeros adultos mayores registrados.");
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número entero válido.");
            }
        }
    }
}
