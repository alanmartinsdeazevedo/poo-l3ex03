import java.util.Random;

public class Dado {
    private int faces;
    private int valorAtual;

    public Dado(int faces) {
        this.faces = faces;
        this.valorAtual = 1;
    }

    public int getFaces() {
        return faces;
    }

    public int getValorAtual() {
        return valorAtual;
    }

    public int lancar() {
        Random random = new Random();
        this.valorAtual = random.nextInt(faces) + 1;
        return this.valorAtual;
    }
}
