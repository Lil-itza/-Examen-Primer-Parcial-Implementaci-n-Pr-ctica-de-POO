public class Empleado {
    private String dni;
    private String nombre;
    private double salarioBase;
    private static int contadorEmpleados = 0;
    
    public Empleado(String dni, String nombre, double salarioBase) {
        setDni(dni);
        setNombre(nombre);
        setSalarioBase(salarioBase);
        contadorEmpleados++;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if (!dni.isEmpty()) {
            this.dni = dni;
        } else {
            this.dni = "00000000";
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.matches("[a-zA-Z\\s]+")) {
            this.nombre = nombre;
        } else {
            System.out.println("el nombre solo puede contener letras");
            this.nombre = "sinNombre";
        }
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase > 0) {
            this.salarioBase = salarioBase;
        } else {
            System.out.println("salario base invalido, es 460");
            this.salarioBase = 460;
        }
    }

    public static int getContadorEmpleados() {
        return contadorEmpleados;
    }
}
