public class Main {
    public static void main(String[] args) {


        Kart kart1 = new Kart();
        Kart kart2 = new Kart();

        Piloto p = new Piloto();
        Piloto pi = new Piloto();
        p.nome = "Bob";
        p.vilao = false;
        pi.nome = "Max";
        pi.vilao = true;

        kart1.nome = "Vermelho";
        kart1.motor.cilindradas = "50";
        kart2.nome = "Azul";
        kart2.motor.cilindradas = "150";

        kart1.motor.velocidadeMaxima = 100;
        kart2.motor.velocidadeMaxima = 120;

        kart1.piloto = p;
        kart2.piloto = pi;

        kart1.pular();
        kart2.fazerDrift();
        kart2.soltarTurbo();

        p.soltaSuperPoder();
        kart1.motor.mostraInfo();
        kart2.motor.mostraInfo();

    }
}
