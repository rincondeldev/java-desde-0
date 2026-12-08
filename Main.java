import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Galleta g1 = new Galleta("chocolate", 8.5, true);
        Galleta g2 = new Galleta("avena");

        Galleta g3 = new Galleta();

        // System.out.println(g1.sabor);
        // System.out.println(g2.sabor);

        // System.out.println(g3.sabor);
        // System.out.println(g3.tamano);
        // System.out.println(g3.tieneChispas);

        // g1.mostrarInfo();
        // g2.mostrarInfo();
        // g1.hornear();
        // g2.hornear();

        // Galleta.hola();

        ArrayList<Galleta> vitrina = new ArrayList<>();
        vitrina.add(new Galleta("chocolate", 8.5, true));
        vitrina.add(new Galleta("avena"));
        vitrina.add(new Galleta());

        for(Galleta g : vitrina){
            g.mostrarInfo();
        }

        Scanner sc = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        ArrayList<String> lista2 = new ArrayList<>(lista);
    }

}