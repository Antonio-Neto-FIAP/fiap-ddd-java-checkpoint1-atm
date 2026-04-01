package FiapBankAtm.entity;

public enum Cor {
    VERDE("\u001B[32m"),
    VERMELHO("\u001B[31m"),
    AMARELO("\u001B[33m"),
    RESET("\u001B[0m");

    private String codigo;

    Cor(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
