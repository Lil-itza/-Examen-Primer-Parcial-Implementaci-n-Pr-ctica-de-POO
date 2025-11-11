import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("REGISTRO DE EMPLEADO DE MEDIO TIEMPO");
            System.out.print("Ingrese DNI: ");
            String dni = sc.nextLine();

            String nombre;
            while (true) {
                
                System.out.print("Ingrese nombre: ");
                nombre = sc.nextLine();
                if (!nombre.matches(".*\\d.*") && !nombre.isEmpty()) {
                    break;
                } else {
                    System.out.println("el nombre no puede contener numeros");
                }
            }

            System.out.print("Ingrese salario base: ");
            double salarioBase = sc.nextDouble();

            System.out.print("Ingrese pago por hora: ");
            double pagoPorHora = sc.nextDouble();

            System.out.print("Ingrese horas trabajadas al mes: ");
            int horasTrabajadasMes = sc.nextInt();

            EmpleadoMedioTiempo emp = new EmpleadoMedioTiempo(dni, nombre, salarioBase, pagoPorHora, horasTrabajadasMes);

            emp.setSalarioBase(salarioBase);
            emp.setNombre(nombre);
            emp.setPagoPorHora(pagoPorHora);
            emp.setHorasTrabajadasMes(horasTrabajadasMes);

            System.out.println("\nEmpleado registrado con exito");
            System.out.println("DNI: " + emp.getDni());
            System.out.println("Nombre: " + emp.getNombre());
            System.out.println("Salario Base: " + emp.getSalarioBase());
            System.out.println("Pago por hora: " + emp.getPagoPorHora());
            System.out.println("Horas trabajadas al mes: " + emp.getHorasTrabajadasMes());

        } catch (InputMismatchException e) {
            System.out.println("Debe ingresar un numero valido");
            return;
        }

        System.out.println("\nTotal de empleados registrados: " + Empleado.getContadorEmpleados());
        sc.close();
    }
}
