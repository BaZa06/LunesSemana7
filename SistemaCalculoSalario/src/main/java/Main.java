public class Main {
    public static void main(String[] args) {
        Empleado emp1 = new Empleado("Luis", 500);
        Empleado emp2 = new Empleado("Blanca", 1500);
        Empleado emp3 = new Empleado("Doctor Malito", 2000);
        Empleado[] empleados = {emp1, emp2, emp3};
        Empresa empresa = new Empresa(empleados);
        double bono = emp1.calcularBono();

        System.out.printf("-----Empleado 1: %s-----%n", emp1);
        emp1.mostrarSalario();

        System.out.println("Bono: " + bono);
        System.out.println("Salario total: " + emp1.calcularSalarioTotal());
        emp1.mostrarMensajeDescuento();

        System.out.printf("-----Empleado 2: %s-----%n", emp2);
        emp2.mostrarSalario();
        System.out.println("Bono: " + bono);
        System.out.println("Salario total: " + emp2.calcularSalarioTotal());
        emp2.mostrarMensajeDescuento();

        System.out.printf("-----Empleado 3: %s-----%n", emp3);
        emp3.mostrarSalario();
        System.out.println("Bono: " + bono);
        System.out.println("Salario total: " + emp3.calcularSalarioTotal());
        emp3.mostrarMensajeDescuento();

        System.out.println("El total de salarios en la empresa es: " + empresa.calcularTotalSalarios());

    }
}
