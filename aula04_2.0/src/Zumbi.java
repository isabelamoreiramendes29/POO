public class Zumbi {

    String nome;
    int idade;
    double vida;



    public double mostraVida(){

        return vida;
    }

    public void transfereVida(Zumbi zumbiAlvo, double quantia){
        if(quantia < vida){
            this.vida = vida - quantia;
            zumbiAlvo.vida = zumbiAlvo.vida + quantia;
            System.out.println(vida);
            System.out.println("Transferência feita");
        }
        else{
            System.out.println("Transferência não feita");
        }


    }


    public void correr(){
     System.out.println("Correndo");
    }
}
