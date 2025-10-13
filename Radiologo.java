import java.util.List;

public class Radiologo extends TrabajadorMedico {

    private List<String> equiposCertificados;
    private double tarifaPorEstudio;
    private int cantidadEstudios;

    public Radiologo(String idEmpleado, String nombreCompleto, String departamento,
                     int aniosExperiencia, double salarioBase,
                     List<String> equiposCertificados, double tarifaPorEstudio) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.equiposCertificados = equiposCertificados;
        this.tarifaPorEstudio = tarifaPorEstudio;
        this.cantidadEstudios = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (cantidadEstudios * tarifaPorEstudio);
    }

    @Override
    public String toString() {
        return super.toString() + " | Equipos: " + equiposCertificados.size() +
               " | Estudios realizados: " + cantidadEstudios;
    }
}
