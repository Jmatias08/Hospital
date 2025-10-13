import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CitaMedica {

    private String idCita;
    private String nombrePaciente;
    private TrabajadorMedico trabajadorAsignado;
    private LocalDateTime fechaHora;
    private String tipoCita;
    private EstadoCita estado;
    private List<String> historialCambios;

    public CitaMedica(String idCita, String nombrePaciente, TrabajadorMedico trabajadorAsignado,
                      LocalDateTime fechaHora, String tipoCita) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.trabajadorAsignado = trabajadorAsignado;
        this.fechaHora = fechaHora;
        this.tipoCita = tipoCita;
        this.estado = EstadoCita.PROGRAMADA;
        this.historialCambios = new ArrayList<>();
    }

    public void reagendar(LocalDateTime nuevaFecha) {
        this.fechaHora = nuevaFecha;
        registrarCambio("Cita reagendada a: " + nuevaFecha);
        this.estado = EstadoCita.REAGENDADA;
    }

    public void cambiarEstado(EstadoCita nuevoEstado) {
        this.estado = nuevoEstado;
        registrarCambio("Estado cambiado a: " + nuevoEstado);
    }

    public void registrarCambio(String descripcion) {
        historialCambios.add(descripcion);
    }

    public String getIdCita() { return idCita; }
    public String getNombrePaciente() { return nombrePaciente; }
    public TrabajadorMedico getTrabajadorAsignado() { return trabajadorAsignado; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getTipoCita() { return tipoCita; }
    public EstadoCita getEstado() { return estado; }
    public List<String> getHistorialCambios() { return Collections.unmodifiableList(historialCambios); }

    @Override
    public String toString() {
        return "Cita ID: " + idCita + " | Paciente: " + nombrePaciente +
               " | Médico: " + trabajadorAsignado.getNombreCompleto() +
               " | Fecha: " + fechaHora + " | Estado: " + estado;
    }
}
