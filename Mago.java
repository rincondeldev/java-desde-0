public class Mago extends Personaje{
    private int mana;

    Mago(String nombre, int vida, int mana) {
        super(nombre, vida);
        this.mana = mana;
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " lanza una bola de fuego (mana: " + mana + ").");
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Mana: " + mana );
    }
    // constructor, recibirDano(), mostrarInfo()... otra vez
}