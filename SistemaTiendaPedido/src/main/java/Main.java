public class Main {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Juan");
        Tienda tienda = new Tienda();

        cliente.realizarPedido(tienda, "Laptop", 1);
    }
}
