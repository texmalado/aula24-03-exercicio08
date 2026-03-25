import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // Nome: Rafael Caetano Braga
        // Matrícula: 1261937255

        Scanner scanner = new Scanner(System.in);

        int numS = 42;
        int cont = 1;
        int tentativa;
        boolean acertou = false;

        System.out.println("Tente adivinhar o número secreto! (0 a 100)");

        while (cont <= 5) {
            System.out.printf("Tentativa %d:%n",cont);
            tentativa = scanner.nextInt();
            if (tentativa == numS) {
                System.out.println("Acertou!");
                acertou = true;
                break;
            }
            else if (tentativa < numS)
                System.out.println("Dica: Tente um número maior.");
            else
                System.out.println("Dica: Tente um número menor.");
            cont++;
        }
        if (!acertou)
            System.out.printf("Você não acertou! o número secreto era %d%n", numS);
    }
}