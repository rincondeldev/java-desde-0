import java.util.ArrayList;
import java.util.HashSet;

public class MainGalleta {
    public static void main(String[] args) {
        Galleta2 g1 = new Galleta2("chocolate", 7);
        Galleta2 g2 = new Galleta2("chocolate", 7);


        HashSet<Galleta2> vitrina = new HashSet<>();
        vitrina.add(g1);
        vitrina.add(g2);

        System.out.println(vitrina.size());

        // System.out.println(vitrina);
        // Object o = g2;
        // System.out.println(g1 == g2);
        // System.out.println(g1.equals(o));
        // System.out.println(g1);

        // System.out.println(Galleta2.getTotalFabricadas());
    }
}
