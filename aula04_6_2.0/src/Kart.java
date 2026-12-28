public class Kart {

    String nome;
    Piloto piloto;

    Motor motor = new Motor();

    public void pular(){
    System.out.println("Pular");

    }
    public void soltarTurbo(){
        System.out.println("Turbo");
    }
    public void fazerDrift(){
        System.out.println("Drift");
    }
}
