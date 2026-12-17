public class MainHerencia {
    public static void main(String[] args) {
        Guerrero g = new Guerrero("Thor", 100, 15);
        Mago m = new Mago("Merlín", 70, 50);
        Arquero a = new Arquero("Legolas", 80, 30);
        // g.recibirDano(30);
        // g.mostrarInfo();
        // g.atacar();
        // m.atacar();
        // a.atacar();

        // m.blandirEspada();

        // m.mostrarInfo();

        Heroe h = new Heroe("Ana", new Arma("espada", 15));

        h.atacar();
        h.arma = new Arma("Arco", 10);
        h.atacar();


    }
}