public abstract class TrabajadorMedico {

    protected String idEmpleado;
    protected String nombreCompleto;
    protected String departamento;
    protected int aniosExperiencia;
    protected double salarioBase;

    public TrabajadorMedico(String idEmpleado, String nombreCompleto, String departamento,
                            int aniosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamento = departamento;
        this.aniosExperiencia = aniosExperiencia;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getDepartamento() {
        return departamento;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String toString() {
        return "ID: " + idEmpleado + " | Nombre: " + nombreCompleto +
               " | Departamento: " + departamento + " | Años Exp: " + aniosExperiencia +
               " | Salario Base: Q" + salarioBase;
    }
}
