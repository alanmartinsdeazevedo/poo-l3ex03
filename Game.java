import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Game {
    private static final String ARQUIVO_RANKING = "ranking.txt";
    private ArrayList<Player> jogadores;
    private Dado dado1;
    private Dado dado2;

    public Game() {
        this.jogadores = new ArrayList<Player>();
        this.dado1 = new Dado(6);
        this.dado2 = new Dado(6);
    }

    public boolean adicionarJogador(String username, int aposta) {
        if (jogadores.size() >= 11) {
            System.out.println("Numero maximo de jogadores atingido (11)!");
            return false;
        }

        if (aposta < 2 || aposta > 12) {
            System.out.println("Aposta invalida!");
            return false;
        }

        for (Player p : jogadores) {
            if (p.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username ja existe!");
                return false;
            }
        }

        Player novoJogador = new Player(username, aposta);
        jogadores.add(novoJogador);
        System.out.println("Jogador " + username + " adicionado com aposta " + aposta + "!");
        return true;
    }

    public int lancarDados() {
        int valor1 = dado1.lancar();
        int valor2 = dado2.lancar();
        int soma = valor1 + valor2;

        System.out.println("\nLANCAMENTO DOS DADOS");
        System.out.println("Dado 1: " + valor1);
        System.out.println("Dado 2: " + valor2);
        System.out.println("Soma: " + soma);
        System.out.println("===========================\n");

        return soma;
    }

    public void verificarVencedores(int numeroSorteado) {
        ArrayList<Player> vencedores = new ArrayList<Player>();

        for (Player p : jogadores) {
            if (p.getAposta() == numeroSorteado) {
                vencedores.add(p);
            }
        }

        if (vencedores.isEmpty()) {
            System.out.println("A maquina venceu! Ninguem acertou o numero " + numeroSorteado);
        } else {
            System.out.println("\nVENCEDORES");
            for (Player vencedor : vencedores) {
                System.out.println("- " + vencedor.getUsername() + " acertou o numero " + numeroSorteado + "!");
                salvarVitoria(vencedor.getUsername());
            }
        }
    }

    private void salvarVitoria(String username) {
        ArrayList<Player> ranking = carregarRanking();
        boolean encontrado = false;

        for (Player p : ranking) {
            if (p.getUsername().equalsIgnoreCase(username)) {
                p.incrementarVitorias();
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            Player novoVencedor = new Player(username, 1);
            ranking.add(novoVencedor);
        }

        salvarRanking(ranking);
    }

    private ArrayList<Player> carregarRanking() {
        ArrayList<Player> ranking = new ArrayList<Player>();
        File arquivo = new File(ARQUIVO_RANKING);

        if (!arquivo.exists()) {
            return ranking;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length == 2) {
                    String username = partes[0];
                    int vitorias = Integer.parseInt(partes[1]);
                    ranking.add(new Player(username, vitorias));
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler ranking: " + e.getMessage());
        }

        return ranking;
    }

    private void salvarRanking(ArrayList<Player> ranking) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_RANKING))) {
            for (Player p : ranking) {
                writer.write(p.getUsername() + "," + p.getVitorias());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar ranking: " + e.getMessage());
        }
    }

    public void exibirTopFive() {
        ArrayList<Player> ranking = carregarRanking();

        if (ranking.isEmpty()) {
            System.out.println("Ainda nao ha vencedores no ranking.");
            return;
        }

        Collections.sort(ranking, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Integer.compare(p2.getVitorias(), p1.getVitorias());
            }
        });

        System.out.println("\n========== TOP FIVE ==========");
        int limite = Math.min(5, ranking.size());
        for (int i = 0; i < limite; i++) {
            Player p = ranking.get(i);
            System.out.println((i + 1) + ". " + p.getUsername() + " - " + p.getVitorias() + " vitoria(s)");
        }
        System.out.println("==============================\n");
    }

    public void limparJogadores() {
        jogadores.clear();
    }

    public int getNumeroJogadores() {
        return jogadores.size();
    }
}
