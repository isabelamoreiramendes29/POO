public class Main {

    public static void main(String[] args) {

        Personagem personagem1 = new Personagem();
        Personagem personagem2 = new Personagem();

        Arma a = new Arma();
        Arma b = new Arma();

        personagem1.arma = a;
        personagem2.arma = b;

        personagem1.nome = "Bob";
        personagem2.nome = "Max";

        personagem1.pontos = 100;
        personagem2.pontos = 200;

        a.poder = 1400;
        b.poder = 1600;

        a.resistencia = 500;
        b.resistencia = 100;

        personagem1.usarArma();
        personagem2.tomarDano();

        a.mostraInfoArma();
        b.mostraInfoArma();
        
    }
}
