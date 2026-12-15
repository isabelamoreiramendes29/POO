public class Main {
    public static void main(String[] args) {

        Zumbi zumbi1 = new Zumbi();
        Zumbi zumbi2 = new Zumbi();
        zumbi1.nome = "Bob";
        zumbi1.idade = 145;
        zumbi1.vida = 78;

        zumbi2.nome = "Bob Esponja";
        zumbi2.idade = 1385;
        zumbi2.vida = 115;
        zumbi2.correr();

        System.out.println(zumbi1.nome + " " + zumbi1.idade);
        System.out.println(zumbi2.nome + " "  + zumbi2.idade);


            zumbi1.transfereVida(zumbi2,200);

        zumbi1.mostraVida();
        zumbi2.mostraVida();
    }
}
