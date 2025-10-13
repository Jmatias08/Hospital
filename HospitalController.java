import java.time.LocalDateTime;
import java.util.*;

public class HospitalController {

    private final HospitalManager manager;

    public HospitalController(HospitalManager manager) {
        this.manager = manager;
    }

    public void registrarTrabajador(TrabajadorMedico t){ 
        manager.registrarTrabajador(t); 
    }
    public List<TrabajadorMedico> obtenerTrabajadores() {
         return manager.getListaTrabajadores(); 
    }
    public void registrarCita(CitaMedica c) { 
        manager.registrarCita(c); 
    }
    public void reagendarCita(String id, LocalDateTime nuevaFecha) {
         manager.reagendarCita(id, nuevaFecha); 
    }
    public List<CitaMedica> listarCitasPorEstado(EstadoCita e) { 
        return manager.listarCitasPorEstado(e); 
    }
    public Map<String, Double> generarReporteNominaPorDepartamento() { 
        return manager.generarReporteNomina(); 
    }
    public List<String> obtenerHistorialReagendamientos() {
         return manager.obtenerHistorialReagendamientos(); 
    }
    public TrabajadorMedico asignarPersonalDisponible(String tipo, LocalDateTime fecha) {
         return manager.asignarPersonalDisponible(tipo, fecha); 
    }
    public void resolverConflictos() { 
        manager.resolverConflictosHorarios(); 
    }
}
