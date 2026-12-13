import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Scanner entrada2 = new Scanner(System.in);
        int npa = entrada.nextInt();
        int np3 = 0;

        if(npa > 60){
            System.out.print("Aprovado");
        }
        else {
            System.out.print("Ficou de NP3");
            np3 = 100 - npa;
            System.out.print("Você precisa de " + np3 + " pontos");

            int nota = entrada2.nextInt();
            if (nota >= np3) {
                System.out.print("Aprovado");
            } else {
                System.out.print("Reprovado");
            }
        }
    }
}
