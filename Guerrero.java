public class Guerrero extends Personaje{
    private int fuerza;

    Guerrero(String nombre, int vida, int fuerza) {
        super(nombre, vida);
        this.fuerza = fuerza;
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " golpea con la espada (" + fuerza + " de dano).");
    }
    // constructor, recibirDano(), mostrarInfo()...
}