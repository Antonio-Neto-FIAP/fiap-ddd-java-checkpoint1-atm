package FiapBankAtm.entity;

import FiapBankAtm.exceptions.CpfJaCadastradoException;
import FiapBankAtm.validacao.Validador;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BancoAtm {
    private List<Conta> contas = new ArrayList<>();
    private Validador validador = new Validador();

    public void cadastrarConta(Conta conta) {
        contas.add(conta);
        System.out.println(Cor.VERDE.getCodigo() + "Conta criada com sucesso!" + Cor.RESET.getCodigo());
    }

    public Optional<Conta> procurarContaPorCpfDoTitular(String cpf) {
        return contas.stream()
                .filter(c -> c.getCpf().equalsIgnoreCase(cpf))
                .findFirst();
    }

    public void validarCpf(String cpf) {
        validador.validarCpf(cpf);
        if (procurarContaPorCpfDoTitular(cpf).isPresent()) {
            throw new CpfJaCadastradoException();
        }
    }

    public Validador getValidador() {
        return validador;
    }
}
