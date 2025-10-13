import java.util.List;
import java.util.Map;

public class HospitalView {

    public String mostrarTrabajadores(List<TrabajadorMedico> lista) {
        if (lista.isEmpty()) return "No hay trabajadores.\n";
        StringBuilder sb = new StringBuilder("=== TRABAJADORES ===\n");
        lista.forEach(t -> sb.append(t).append("\n"));
        return sb.toString();
    }

    public String mostrarCitas(List<CitaMedica> lista) {
        if (lista.isEmpty()) return "No hay citas.\n";
        StringBuilder sb = new StringBuilder("=== CITAS ===\n");
        lista.forEach(c -> sb.append(c).append("\n"));
        return sb.toString();
    }

    public String mostrarNomina(Map<String, Double> mapa) {
        if (mapa.isEmpty()) return "No hay datos de nómina.\n";
        StringBuilder sb = new StringBuilder("=== NÓMINA POR DEPARTAMENTO ===\n");
        mapa.forEach((d, v) -> sb.append(d).append(": Q").append(String.format("%.2f", v)).append("\n"));
        return sb.toString();
    }

    public String mostrarHistorial(List<String> hist) {
        if (hist.isEmpty()) return "No hay reagendamientos.\n";
        StringBuilder sb = new StringBuilder("=== HISTORIAL DE REAGENDAMIENTOS ===\n");
        hist.forEach(h -> sb.append(h).append("\n"));
        return sb.toString();
    }
}
