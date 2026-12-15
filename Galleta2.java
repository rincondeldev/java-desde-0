import java.util.Objects;

public class Galleta2 {
    private String sabor;
    private double tamano;
    private static int totalFabricadas = 0;

    public Galleta2(String sabor, double tamano) {
        this.sabor = sabor;
        this.tamano = tamano;
        totalFabricadas++;
    }

    public static int getTotalFabricadas(){
        return totalFabricadas;
    }

    @Override
    public String toString(){
        return "Galleta de " + sabor + "(" + tamano +" cm)";
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Galleta2 otra = (Galleta2)o;
        return Double.compare(tamano, otra.tamano) == 0 && Objects.equals(sabor, otra.sabor);
    }

    @Override
    public int hashCode(){
        return Objects.hash(sabor, tamano);
    }
}
