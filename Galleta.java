public class Galleta {
    String sabor;
    double tamano;
    boolean tieneChispas;

    Galleta(String sabor, double tamano, boolean tieneChispas){
        this.sabor = sabor;
        this.tamano = tamano;
        this.tieneChispas = tieneChispas;
    }

    Galleta(String sabor){
        this(sabor, 8, false);
    }

    Galleta() {
        this("simple");
    }

    void mostrarInfo() {
        System.out.println("Galleta de " + sabor + ", " 
                            + tamano + "cm, chispas " + tieneChispas);
    }

    void hornear() {
        System.out.println("Horneando galleta de " + sabor + "...");
    }

    static void hola(){
        System.out.println("Hola soy una galleta");
    }
}
