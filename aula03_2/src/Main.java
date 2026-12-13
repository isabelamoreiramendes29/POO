import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int numero = entrada.nextInt();
        double soma = 0;
        int k = 0;

        while(numero !=0){

            soma = numero + soma;
            k++;
            numero = entrada.nextInt();

        }
        double media;
        media = soma/k;
        System.out.println( "Soma: " + soma + " Média: " + media);
    }
}
