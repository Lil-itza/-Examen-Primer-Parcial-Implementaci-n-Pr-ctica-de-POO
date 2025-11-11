public class EmpleadoMedioTiempo extends Empleado {
    private double pagoPorHora;
    private int horasTrabajadasMes;

    public EmpleadoMedioTiempo(String dni, String nombre, double salarioBase, double pagoPorHora, int horasTrabajadasMes) {
        super(dni, nombre, salarioBase);
        setPagoPorHora(pagoPorHora);
        setHorasTrabajadasMes(horasTrabajadasMes);
    }

    public double getPagoPorHora() {
        return pagoPorHora;
    }

    public void setPagoPorHora(double pagoPorHora) {
        if (pagoPorHora > 0) {
            this.pagoPorHora = pagoPorHora;
        } else {
            System.out.println("pago por hora invalido, se asigna 10");
            this.pagoPorHora = 10;
        }
    }

    public int getHorasTrabajadasMes() {
        return horasTrabajadasMes;
    }

    public void setHorasTrabajadasMes(int horasTrabajadasMes) {
        if (horasTrabajadasMes > 0) {
            this.horasTrabajadasMes = horasTrabajadasMes;
        } else {
            System.out.println("horas trabajadas invalidas, se asigna 1");
            this.horasTrabajadasMes = 1;
        }
    }
}
