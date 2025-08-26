package classes;

import java.io.Serializable;

public class Varinha implements Serializable {
    private final String madeira;
    private final String nucleo;
    private final double comprimento;

    public Varinha(String madeira, String nucleo, double comprimento) {
        this.madeira = madeira;
        this.nucleo = nucleo;
        this.comprimento = comprimento;
    }

    public String getMadeira() {
        return madeira;
    }

    public String getNucleo() {
        return nucleo;
    }

    public double getComprimento() {
        return comprimento;
    }

    public String toString() {
        return "Varinha{" +
                "madeira='" + this.madeira + '\'' +
                ", nucleo='" + this.nucleo + '\'' +
                ", comprimento=" + this.comprimento +
                '}';
    }
}
