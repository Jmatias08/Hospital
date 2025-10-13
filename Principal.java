import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalManager manager = new HospitalManager();
        HospitalController controller = new HospitalController(manager);
        HospitalView view = new HospitalView();

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            System.out.print("Ingrese una opción: ");
            int op = Integer.parseInt(sc.nextLine());

            try {
                switch (op) {
                    case 1:
                        registrarTrabajador(sc, controller);
                        break;
                    case 2:
                        System.out.println(view.mostrarTrabajadores(controller.obtenerTrabajadores()));
                        break;
                    case 3:
                        registrarCita(sc, controller);
                        break;
                    case 4:
                        reagendar(sc, controller);
                        break;
                    case 5:
                        System.out.println(view.mostrarCitas(controller.listarCitasPorEstado(EstadoCita.PROGRAMADA)));
                        break;
                    case 6:
                        System.out.println(view.mostrarNomina(controller.generarReporteNominaPorDepartamento()));
                        break;
                    case 7:
                        System.out.println(view.mostrarHistorial(controller.obtenerHistorialReagendamientos()));
                        break;
                    case 8:
                        controller.resolverConflictos();
                        System.out.println("Conflictos de horarios resueltos correctamente.");
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        salir = true;
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("=====================================");
        System.out.println("        SISTEMA HOSPITALARIO         ");
        System.out.println("=====================================");
        System.out.println("1. Registrar trabajador");
        System.out.println("2. Listar trabajadores");
        System.out.println("3. Registrar cita médica");
        System.out.println("4. Reagendar cita");
        System.out.println("5. Listar citas programadas");
        System.out.println("6. Generar reporte de nómina");
        System.out.println("7. Ver historial de reagendamientos");
        System.out.println("8. Resolver conflictos de horarios");
        System.out.println("0. Salir");
        System.out.println("=====================================");
    }

    private static void registrarTrabajador(Scanner sc, HospitalController controller) {
        System.out.println("Tipo de trabajador (DoctorGeneral / Cirujano / Enfermero / Radiologo):");
        String tipo = sc.nextLine().trim();

        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Departamento: ");
        String depto = sc.nextLine();
        System.out.print("Años experiencia: ");
        int anios = Integer.parseInt(sc.nextLine());
        System.out.print("Salario base: ");
        double base = Double.parseDouble(sc.nextLine());

        TrabajadorMedico t = null;

        if (tipo.equalsIgnoreCase("DoctorGeneral")) {
            t = new DoctorGeneral(id, nombre, depto, anios, base, "General", 10, 50);
        } else if (tipo.equalsIgnoreCase("Cirujano")) {
            t = new Cirujano(id, nombre, depto, anios, base, List.of("Cardíaca", "Neuro"), 500, 200);
        } else if (tipo.equalsIgnoreCase("Enfermero")) {
            t = new Enfermero(id, nombre, depto, anios, base, "diurno", "Nivel 2", 300);
        } else if (tipo.equalsIgnoreCase("Radiologo")) {
            t = new Radiologo(id, nombre, depto, anios, base, List.of("RMN", "TC"), 150);
        } else {
            System.out.println("Tipo no reconocido.");
            return;
        }

        controller.registrarTrabajador(t);
        System.out.println("Trabajador registrado exitosamente.");
    }

    private static void registrarCita(Scanner sc, HospitalController controller) {
        System.out.print("ID cita: ");
        String id = sc.nextLine();
        System.out.print("Nombre paciente: ");
        String paciente = sc.nextLine();
        System.out.print("Tipo trabajador (DoctorGeneral / Cirujano / Enfermero / Radiologo): ");
        String tipo = sc.nextLine();
        System.out.print("Fecha (yyyy-MM-dd HH:mm): ");
        String fechaStr = sc.nextLine();
        LocalDateTime fecha = LocalDateTime.parse(fechaStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        TrabajadorMedico t = controller.asignarPersonalDisponible(tipo, fecha);
        if (t == null) {
            System.out.println("No hay personal disponible de tipo " + tipo + " en esa fecha.");
            return;
        }

        CitaMedica c = new CitaMedica(id, paciente, t, fecha, tipo);
        controller.registrarCita(c);
        System.out.println("Cita registrada con éxito.");
    }

    private static void reagendar(Scanner sc, HospitalController controller) {
        System.out.print("ID cita a reagendar: ");
        String id = sc.nextLine();
        System.out.print("Nueva fecha (yyyy-MM-dd HH:mm): ");
        String fechaStr = sc.nextLine();
        LocalDateTime fecha = LocalDateTime.parse(fechaStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        controller.reagendarCita(id, fecha);
        System.out.println("Cita reagendada correctamente.");
    }
}
