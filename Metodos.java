import java.util.Scanner;

public class Metodos {

    static void mostrarEncabezado(){
        System.out.println("=== Galletas Dev 2026 ===");
    }

    static void hornear(String sabor) {
        mostrarEncabezado();
        System.out.println("Horneando galleta de "+ sabor+"...");
        System.out.println("Listo");
    }

    static void hornear(String sabor, int cantidad) {
        mostrarEncabezado();
        System.out.println("Horneando" + cantidad + " de galletas de "+ sabor+"...");
        System.out.println("Listo");
    }

    static double calcularTotal(double precio, int cantidad){
        return precio * cantidad;
        
    }

    static void imprimirTotal(double precio, int cantidad){
        System.out.println("Total: $" + precio * cantidad);
    }

    static boolean esCaro(double precio) {
        return precio > 50;
    }

    static double calcularTotal(double precio, int cantidad, double descuento){
        double total = precio * cantidad;
        return total - (total * descuento) / 100;
    }

    static void mostrarMenu(){
        System.out.println("\n1. Hornear galleta");
        System.out.println("2. Calcular total");
        System.out.println("3. Salir");
        System.out.println("Elige una opción");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        mostrarEncabezado();

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Sabor :");
                    String sabor = sc.next();
                    hornear(sabor);                    
                    break;
                case 2:
                    System.out.println("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.println("Cantidad:");
                    int cantidad = sc.nextInt();
                    System.out.println("Total: $" + calcularTotal(precio, cantidad));
                    break;
                case 3:
                    System.out.println("Hasta Luego!!!!");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while(opcion != 3);

        sc.close();
    }
}