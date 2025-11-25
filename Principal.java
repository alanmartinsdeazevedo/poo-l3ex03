import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Game game = new Game();

        System.out.println("===============================");
        System.out.println("         JOGO DE DADOS        ");
        System.out.println("===============================");

        game.exibirTopFive();

        System.out.println("Pressione ENTER para continuar...");
        scanner.nextLine();

        boolean continuarJogando = true;

        while (continuarJogando) {
            game.limparJogadores();

            System.out.println("\nNOVA RODADA");
            System.out.print("Quantos jogadores vao jogar? ");
            int numJogadores = scanner.nextInt();
            scanner.nextLine();

            if (numJogadores < 1 || numJogadores > 11) {
                System.out.println("Numero de jogadores invalido!");
                continue;
            }

            for (int i = 0; i < numJogadores; i++) {
                boolean adicionado = false;
                while (!adicionado) {
                    System.out.println("\n--- Jogador " + (i + 1) + " ---");
                    System.out.print("Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Aposta (entre 2 e 12): ");
                    int aposta = scanner.nextInt();
                    scanner.nextLine();

                    adicionado = game.adicionarJogador(username, aposta);
                }
            }

            System.out.println("\n" + game.getNumeroJogadores() + " jogador(es) cadastrado(s)!");
            System.out.println("\nLancando os dados...");
            System.out.println("Pressione ENTER para lancar...");
            scanner.nextLine();

            int numeroSorteado = game.lancarDados();

            game.verificarVencedores(numeroSorteado);

            System.out.print("\nDeseja jogar novamente? (S/N): ");
            String resposta = scanner.nextLine();
            continuarJogando = resposta.equalsIgnoreCase("S");

            if (continuarJogando) {
                game.exibirTopFive();
            }
        }

        System.out.println("\nRANKING");
        game.exibirTopFive();
        System.out.println("\nObrigado por jogar!");

        scanner.close();
    }
}
