
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class HospitalManager {

    private final List<TrabajadorMedico> listaTrabajadores;
    private final List<CitaMedica> listaCitas;
    private final List<String> historialGlobal;
    private static final long DURACION_CITA_MIN = 60;

    public HospitalManager() {
        listaTrabajadores = new ArrayList<>();
        listaCitas = new ArrayList<>();
        historialGlobal = new ArrayList<>();
    }

    // ===================== TRABAJADORES =====================
    public void registrarTrabajador(TrabajadorMedico t) {
        if (t == null) throw new IllegalArgumentException("Trabajador nulo.");
        if (listaTrabajadores.stream().anyMatch(x -> x.getIdEmpleado().equalsIgnoreCase(t.getIdEmpleado())))
            throw new IllegalArgumentException("Ya existe un trabajador con ese ID.");
        listaTrabajadores.add(t);
    }

    public List<TrabajadorMedico> getListaTrabajadores() {
        return Collections.unmodifiableList(listaTrabajadores);
    }

    // ===================== CITAS =====================
    public void registrarCita(CitaMedica c) {
        if (c == null) throw new IllegalArgumentException("Cita nula.");
        if (listaCitas.stream().anyMatch(x -> x.getIdCita().equalsIgnoreCase(c.getIdCita())))
            throw new IllegalArgumentException("Ya existe una cita con ese ID.");

        TrabajadorMedico t = c.getTrabajadorAsignado();
        if (listaTrabajadores.stream().noneMatch(x -> x.getIdEmpleado().equalsIgnoreCase(t.getIdEmpleado())))
            throw new IllegalArgumentException("El trabajador asignado no está registrado.");

        if (tieneConflicto(t, c.getFechaHora()))
            throw new IllegalArgumentException("El trabajador tiene otra cita a esa hora.");

        listaCitas.add(c);
    }

    private boolean fechasSeSolapan(LocalDateTime a, LocalDateTime b) {
        return a.isBefore(b.plusMinutes(DURACION_CITA_MIN)) && b.isBefore(a.plusMinutes(DURACION_CITA_MIN));
    }

    public boolean tieneConflicto(TrabajadorMedico t, LocalDateTime fecha) {
        for (CitaMedica c : listaCitas) {
            if (c.getTrabajadorAsignado().getIdEmpleado().equalsIgnoreCase(t.getIdEmpleado())) {
                if (fechasSeSolapan(c.getFechaHora(), fecha)) return true;
            }
        }
        return false;
    }

    public void reagendarCita(String id, LocalDateTime nuevaFecha) {
        CitaMedica cita = buscarCitaPorId(id).orElseThrow(() -> new IllegalArgumentException("No existe cita con ese ID."));
        TrabajadorMedico t = cita.getTrabajadorAsignado();

        if (tieneConflictoExcepto(t, nuevaFecha, cita))
            throw new IllegalArgumentException("Conflicto en la nueva fecha.");

        cita.reagendar(nuevaFecha);
        historialGlobal.add("Reagendada cita " + id + " a " + nuevaFecha);
    }

    private boolean tieneConflictoExcepto(TrabajadorMedico t, LocalDateTime fecha, CitaMedica excluir) {
        for (CitaMedica c : listaCitas) {
            if (c == excluir) continue;
            if (c.getTrabajadorAsignado().getIdEmpleado().equalsIgnoreCase(t.getIdEmpleado()) &&
                fechasSeSolapan(c.getFechaHora(), fecha))
                return true;
        }
        return false;
    }

    public Optional<CitaMedica> buscarCitaPorId(String id) {
        return listaCitas.stream().filter(c -> c.getIdCita().equalsIgnoreCase(id)).findFirst();
    }

    public List<CitaMedica> listarCitasPorEstado(EstadoCita estado) {
        return listaCitas.stream().filter(c -> c.getEstado() == estado).collect(Collectors.toList());
    }

    public Map<String, Double> generarReporteNomina() {
        Map<String, Double> res = new HashMap<>();
        for (TrabajadorMedico t : listaTrabajadores) {
            res.merge(t.getDepartamento(), t.calcularSalario(), Double::sum);
        }
        return res;
    }

    public TrabajadorMedico asignarPersonalDisponible(String tipo, LocalDateTime fecha) {
        return listaTrabajadores.stream()
                .filter(t -> t.getClass().getSimpleName().equalsIgnoreCase(tipo))
                .filter(t -> !tieneConflicto(t, fecha))
                .findFirst()
                .orElse(null);
    }

    public void resolverConflictosHorarios() {
        Map<String, List<CitaMedica>> porMedico = new HashMap<>();
        for (CitaMedica c : listaCitas) {
            porMedico.computeIfAbsent(c.getTrabajadorAsignado().getIdEmpleado(), k -> new ArrayList<>()).add(c);
        }
        for (List<CitaMedica> citas : porMedico.values()) {
            citas.sort(Comparator.comparing(CitaMedica::getFechaHora));
            for (int i = 0; i < citas.size() - 1; i++) {
                CitaMedica a = citas.get(i), b = citas.get(i + 1);
                if (fechasSeSolapan(a.getFechaHora(), b.getFechaHora())) {
                    LocalDateTime nueva = a.getFechaHora().plusMinutes(DURACION_CITA_MIN);
                    if (!tieneConflictoExcepto(b.getTrabajadorAsignado(), nueva, b)) {
                        b.reagendar(nueva);
                        historialGlobal.add("Auto-reagendada cita " + b.getIdCita() + " a " + nueva);
                    }
                }
            }
        }
    }

    public List<String> obtenerHistorialReagendamientos() {
        return Collections.unmodifiableList(historialGlobal);
    }
}
