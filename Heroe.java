public class Heroe {
    String nombre;
    Arma arma;

    Heroe(String nombre, Arma arma){
        this.nombre = nombre;
        this.arma = arma;
    }

    void atacar(){
        System.out.println(nombre + " ataca con " + arma.nombre + " (" + arma.dano + ")");
    }
}
