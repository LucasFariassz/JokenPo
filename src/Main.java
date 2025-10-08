import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    String[] opcoes = {"pedra", "papel", "tesoura"};
    String jogarNovamente;

    do {
        String escolha;
        do {
            System.out.println("Escolha sua opção: pedra, papel ou tesoura:");
            escolha = scanner.nextLine().toLowerCase();
            if (!escolha.equals("pedra") && !escolha.equals("papel") && !escolha.equals("tesoura")){
                System.out.println("Entrada invalida escolha novamente. ");
            }
        } while (!escolha.equals("pedra") && !escolha.equals("papel") && !escolha.equals("tesoura"));

        Jogada jogador;
        switch (escolha){
            case "pedra": jogador = new Pedra(); break;
            case "papel": jogador = new Papel(); break;
            case "tesoura": jogador = new Tesoura(); break;
            default: System.out.println("Escolha invalida!");
                return;
        }

        Jogada [] jogadas = {new Pedra(), new Papel(), new Tesoura()};
        Jogada computador = jogadas[random.nextInt(3)];

        System.out.println("Voce escolheu: " + jogador.getNome());
        System.out.println("O computador escolheu: " + computador.getNome());
        System.out.println(jogador.comparar(computador));

        System.out.println("Gostaria de jogar novamente? (s/n): ");
        jogarNovamente = scanner.nextLine().toLowerCase();

    } while (jogarNovamente.equals("s"));

    System.out.println("Obrigado por Jogar!");

    }
}
