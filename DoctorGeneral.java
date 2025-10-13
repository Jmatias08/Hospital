public class DoctorGeneral extends TrabajadorMedico {

    private String especializacion;
    private int capacidadPacientesDia;
    private double tarifaConsulta;
    private int numeroConsultas;

    public DoctorGeneral(String idEmpleado, String nombreCompleto, String departamento,
                         int aniosExperiencia, double salarioBase,
                         String especializacion, int capacidadPacientesDia, double tarifaConsulta) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.especializacion = especializacion;
        this.capacidadPacientesDia = capacidadPacientesDia;
        this.tarifaConsulta = tarifaConsulta;
        this.numeroConsultas = 0;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (numeroConsultas * tarifaConsulta);
    }

    public int getCapacidadPacientesDia() {
        return capacidadPacientesDia;
    }

    public void setNumeroConsultas(int numeroConsultas) {
        this.numeroConsultas = numeroConsultas;
    }

    @Override
    public String toString() {
        return super.toString() + " | Especialización: " + especializacion +
               " | Consultas: " + numeroConsultas;
    }
}
