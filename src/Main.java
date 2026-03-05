import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final List<Mascota> mascotas = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int contadorMascota = 1;
    private static int contadorRegistro = 1;

    public static void main(String[] args) {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1 -> registrarMascota();
                case 2 -> asociarDispositivo();
                case 3 -> registrarUbicacion();
                case 4 -> consultarMascota();
                case 5 -> listarMascotas();
                case 0 -> System.out.println("\nPrograma finalizado.");
                default -> System.out.println("\nOpción inválida. Intente de nuevo.\n");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            MENÚ PRINCIPAL            ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Registrar mascota                ║");
        System.out.println("║  2. Asociar dispositivo a mascota    ║");
        System.out.println("║  3. Registrar ubicación              ║");
        System.out.println("║  4. Consultar información de mascota ║");
        System.out.println("║  5. Listar todas las mascotas        ║");
        System.out.println("║  0. Salir                            ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    // Caso 1: Registrar mascota
    private static void registrarMascota() {
        System.out.println("\n--- Registrar Mascota ---");
        String nombre = leerTexto("Nombre: ");
        String especie = leerTexto("Especie: ");
        String estado = leerTexto("Estado (ej: activo, perdido): ");

        Mascota mascota = new Mascota(contadorMascota++, nombre, especie, estado);
        mascotas.add(mascota);
        System.out.println("\nMascota registrada exitosamente:");
        System.out.println(mascota + "\n");
    }

    // Caso 2: Asociar dispositivo con mascota
    private static void asociarDispositivo() {
        System.out.println("\n--- Asociar Dispositivo a Mascota ---");
        listarMascotas();
        int idMascota = leerEntero("ID de la mascota: ");
        Mascota mascota = buscarPorId(idMascota);

        if (mascota == null) {
            System.out.println("\nNo se encontró la mascota con ID " + idMascota + ".\n");
            return;
        }

        String codigo = leerTexto("Código del dispositivo: ");
        String estado = leerTexto("Estado del dispositivo (ej: activo, inactivo): ");
        mascota.asignarDispositivo(codigo, estado);
        System.out.println("\nDispositivo asociado exitosamente.\n");
    }

    // Caso 3: Registrar ubicación manualmente
    private static void registrarUbicacion() {
        System.out.println("\n--- Registrar Ubicación ---");
        listarMascotas();
        int idMascota = leerEntero("ID de la mascota: ");
        Mascota mascota = buscarPorId(idMascota);

        if (mascota == null || mascota.getDispositivo() == null) {
            System.out.println("\nNo se pudo registrar. Verifique que la mascota existe y tiene dispositivo asignado.\n");
            return;
        }

        String ubicacion = leerTexto("Información de ubicación (ej: Lat 9.9341, Lon -84.0877): ");
        mascota.getDispositivo().registrarUbicacion(contadorRegistro++, ubicacion);
        System.out.println("\nUbicación registrada exitosamente.\n");
    }

    // Caso 4: Consultar información de mascota
    private static void consultarMascota() {
        System.out.println("\n--- Consultar Información de Mascota ---");
        int idMascota = leerEntero("ID de la mascota: ");
        Mascota mascota = buscarPorId(idMascota);

        if (mascota == null) {
            System.out.println("\nMascota no encontrada.\n");
            return;
        }

        System.out.println("\n══════════════════════════════════");
        System.out.println("  Mascota: " + mascota.getNombre());
        System.out.println("  ID:      " + mascota.getId());
        System.out.println("  Especie: " + mascota.getEspecie());
        System.out.println("  Estado:  " + mascota.getEstado());
        System.out.println("══════════════════════════════════");

        DispositivoLocalizacion dispositivo = mascota.getDispositivo();
        if (dispositivo == null) {
            System.out.println("  Sin dispositivo asignado.");
        } else {
            System.out.println("  Dispositivo: " + dispositivo.getCodigoDispositivo()
                    + " [" + dispositivo.getEstadoDispositivo() + "]");
            List<RegistroUbicacion> registros = dispositivo.getRegistros();
            if (registros.isEmpty()) {
                System.out.println("  Sin registros de ubicación.");
            } else {
                System.out.println("  Registros de ubicación:");
                for (RegistroUbicacion r : registros) {
                    System.out.println("    → " + r);
                }
            }
        }
        System.out.println("══════════════════════════════════\n");
    }

    // Caso 5: Listar mascotas
    private static void listarMascotas() {
        System.out.println("\n--- Lista de Mascotas ---");
        if (mascotas.isEmpty()) {
            System.out.println("  No hay mascotas registradas.\n");
        } else {
            for (Mascota m : mascotas) {
                System.out.println("  [" + m.getId() + "] " + m.getNombre()
                        + " (" + m.getEspecie() + ") - " + m.getEstado());
            }
            System.out.println();
        }
    }

    private static Mascota buscarPorId(int id) {
        for (Mascota m : mascotas) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    private static String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }
}