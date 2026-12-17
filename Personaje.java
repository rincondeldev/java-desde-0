public class Personaje {
    protected String nombre;
    protected int vida;

    public Personaje(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
    }

    public void recibirDano(int dano) {
        vida -= dano;
        if (vida < 0) {
            vida = 0;
        }
    }

    public void atacar() {
        System.out.println(nombre + " ataca.");
    }

    public void mostrarInfo() {
        System.out.println(nombre + " | Vida: " + vida);
    }

    public void blandirEspada(){
        System.out.println(nombre + " levanta la espada");
    }
}