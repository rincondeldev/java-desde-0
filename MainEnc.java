public class MainEnc {
    public static void main(String[] args) {
        Producto p = new Producto("Galleta de avena", 15, 10);
        p.mostrarInfo();

        System.out.println("Precio: " + p.getPrecio());

        p.setPrecio(20);
        p.mostrarInfo();

        try {
            p.setPrecio(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
