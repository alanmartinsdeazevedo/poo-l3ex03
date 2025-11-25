public class Player {
    private String username;
    private int aposta;
    private int vitorias;

    public Player(String username, int aposta) {
        this.username = username;
        this.aposta = aposta;
        this.vitorias = 0;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAposta() {
        return aposta;
    }

    public void setAposta(int aposta) {
        this.aposta = aposta;
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public void incrementarVitorias() {
        this.vitorias++;
    }
}
