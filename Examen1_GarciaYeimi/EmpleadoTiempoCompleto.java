public class EmpleadoTiempoCompleto extends Empleado {
  
    private double bonoAnual;

    public EmpleadoTiempoCompleto(String dni, String nombre, double salarioBase, double bonoAnual) {
        super(dni, nombre, salarioBase);
        setBonoAnual(bonoAnual);
    }

    public double getBonoAnual() {
        return bonoAnual;
    }

    public void setBonoAnual(double bonoAnual) {
        if (bonoAnual > 0) {
            this.bonoAnual = bonoAnual;
        } else {
            System.out.println("Error: bono anual invalido, se asigna 0");
            this.bonoAnual = 0;
        }
    }
}
