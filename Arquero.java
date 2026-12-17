public class Arquero extends Personaje {
    private int flechas;

    Arquero(String nombre, int vida, int flechas){
        super(nombre, vida);
        this.flechas = flechas;
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " dispara una flecha (" + flechas + " restantes).");
    }
    // constructor, recibirDano(), mostrarInfo()...
}