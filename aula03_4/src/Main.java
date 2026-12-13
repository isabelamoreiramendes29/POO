import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int alunos = entrada.nextInt();

        switch (alunos){
            case 10:
                System.out.print("Sala I-16");
                break;

            case 20:
                System.out.print("Sala I-16");
                break;

            case 30:
                System.out.print("Sala I-22");
                break;

            default:
                System.out.print("Número de alunos inválido");
        }
    }
}
