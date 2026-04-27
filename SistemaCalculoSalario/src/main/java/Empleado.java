public class Empleado {
    String nombre;
    double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public void mostrarSalario(){
        System.out.println("Salario base: " + salarioBase);
    }

    public double calcularBono(){
        return salarioBase * 0.10;
    }

    public double calcularSalarioTotal(){
        return salarioBase + calcularBono();
    }

    public boolean aplicaDescuento(){
        return salarioBase > 400;
    }
    public void mostrarMensajeDescuento(){
        if (aplicaDescuento()) {
            System.out.println("Aplica descuento en beneficios.");
        } else {
            System.out.println("No aplica descuento en beneficios.");
        }
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Empleado ");
        sb.append("nombre:'").append(nombre).append('\'');
        return sb.toString();
    }
}
