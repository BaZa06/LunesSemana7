public class Empresa {
    Empleado [] empleados;

    public Empresa(Empleado[] empleados) {
        this.empleados = empleados;
    }

    public double calcularTotalSalarios(){
        double total = 0;

        for (Empleado emp : empleados) {
            total += emp.calcularSalarioTotal();
        }
        return total;
    }
}
