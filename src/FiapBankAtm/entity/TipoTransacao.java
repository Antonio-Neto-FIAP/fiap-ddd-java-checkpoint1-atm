package FiapBankAtm.entity;

public enum TipoTransacao {
    DEPOSITO("Deposito", Cor.VERDE),
    SAQUE("Saque", Cor.VERMELHO);

    private String nome;
    private Cor cor;

    TipoTransacao(String nome, Cor cor) {
        this.nome = nome;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public Cor getCor() {
        return cor;
    }
}
