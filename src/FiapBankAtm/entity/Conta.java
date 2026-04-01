package FiapBankAtm.entity;

import FiapBankAtm.exceptions.SaldoInsuficienteException;
import FiapBankAtm.exceptions.ValorInvalidoException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Conta {

    private String titular;
    private String cpf;
    private String senha;
    private BigDecimal saldo;
    private List<Transacao> historico;

    public Conta(String titular, String cpf, String senha) {
        this.titular = titular.strip().toLowerCase();
        this.cpf = cpf;
        this.senha = senha;
        this.saldo = BigDecimal.ZERO;
        this.historico = new ArrayList<>();
    }

    public void sacar(BigDecimal valor) {
        if (valor.doubleValue() < 0) throw new ValorInvalidoException();
        if (valor.doubleValue() > saldo.doubleValue()) throw new SaldoInsuficienteException();

        saldo = saldo.subtract(valor);
        adicionarTransacaoAoHistorico(new Transacao(TipoTransacao.SAQUE, valor));
    }

    public void depositar(BigDecimal valor) {
        if (valor.doubleValue() < 0) throw new ValorInvalidoException();

        saldo = saldo.add(valor);
        adicionarTransacaoAoHistorico(new Transacao(TipoTransacao.DEPOSITO, valor));
    }

    public void adicionarTransacaoAoHistorico(Transacao transacao) {
        historico.add(transacao);
    }

    public boolean verificarSenhaCorreta(String senha) {
        return this.senha.equals(senha);
    }

    public String getPrimeiroNomeTitular() {
        return titular.split(" ")[0].toUpperCase();
    }

    public String getTitular() {
        return titular;
    }

    public String getCpf() {
        return cpf;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public List<Transacao> getHistorico() {
        return historico;
    }
}
