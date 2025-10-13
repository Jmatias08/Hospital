import java.util.List;

public class Cirujano extends TrabajadorMedico {

    private List<String> tiposOperaciones;
    private int horasCirugia;
    private double bonoRiesgo;
    private double tarifaHora;

    public Cirujano(String idEmpleado, String nombreCompleto, String departamento,
                    int aniosExperiencia, double salarioBase,
                    List<String> tiposOperaciones, double bonoRiesgo, double tarifaHora) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.tiposOperaciones = tiposOperaciones;
        this.bonoRiesgo = bonoRiesgo;
        this.tarifaHora = tarifaHora;
        this.horasCirugia = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasCirugia * tarifaHora) + bonoRiesgo;
    }

    public void setHorasCirugia(int horas) {
        this.horasCirugia = horas;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cirujano (" + tiposOperaciones.size() + " operaciones)";
    }
}
