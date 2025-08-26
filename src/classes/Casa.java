package classes;

import java.io.Serializable;

public enum Casa implements Serializable {
    GRIFINORIA("Grifinória"),
    SONSERINA("Sonserina"),
    CORVINAL("Corvinal"),
    LUFA_LUFA("Lufa-Lufa");

    private final String casaFormatada;

    Casa(String casaFormatada) {
        this.casaFormatada = casaFormatada;
    }

    public String getCasaFormatada() {
        return casaFormatada;
    }
}
