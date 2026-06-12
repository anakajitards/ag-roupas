package enums;

// ENUM COMPLETO
// Cada tamanho possui uma sigla e uma medida aproximada em centímetros.
public enum Tamanho {

    P("P", 60),
    M("M", 70),
    G("G", 80);

    private final String sigla;
    private final int medidaCm;

    Tamanho(String sigla, int medidaCm) {
        this.sigla = sigla;
        this.medidaCm = medidaCm;
    }

    public String getSigla() {
        return sigla;
    }

    public int getMedida() {
        return medidaCm;
    }
}