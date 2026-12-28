public class Personagem {

    String nome;
    int pontos;

    Arma arma;

    public void usarArma(){
        this.arma.resistencia = arma.resistencia -2;
    }
    public void tomarDano(){
        this.pontos = pontos - 5;
    }
}
