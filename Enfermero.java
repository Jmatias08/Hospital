public class Enfermero extends TrabajadorMedico {

    private String tipoTurno;
    private String nivelCertificacion;
    private double bonificacionNocturna;

    public Enfermero(String idEmpleado, String nombreCompleto, String departamento,
                     int aniosExperiencia, double salarioBase,
                     String tipoTurno, String nivelCertificacion, double bonificacionNocturna) {
        super(idEmpleado, nombreCompleto, departamento, aniosExperiencia, salarioBase);
        this.tipoTurno = tipoTurno;
        this.nivelCertificacion = nivelCertificacion;
        this.bonificacionNocturna = bonificacionNocturna;
    }

    @Override
    public double calcularSalario() {
        if (tipoTurno.equalsIgnoreCase("nocturno")) {
            return salarioBase + bonificacionNocturna;
        }
        return salarioBase;
    }

    @Override
    public String toString() {
        return super.toString() + " | Turno: " + tipoTurno +
               " | Certificación: " + nivelCertificacion;
    }
}
