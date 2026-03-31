package FiapBankAtm.validacao;

import FiapBankAtm.exceptions.CpfInvalidoException;
import FiapBankAtm.exceptions.CpfJaCadastradoException;
import FiapBankAtm.exceptions.NomeInvalidoException;
import FiapBankAtm.exceptions.SenhaInvalidaException;

public class Validador {

    private String CPF_REGEX = "^\\d{3}\\.\\d{3}\\.\\d{3}\\.\\d{2}$";
    private String SENHA_REGEX =  "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";
    private String NOME_TITULAR_REGEX = "^[A-Za-z]{2,}( [A-Za-z]{2,})+$";

    public void validarCpf(String cpf) {
        if (!cpf.matches(CPF_REGEX)) {
            throw new CpfInvalidoException();
        }
    }

    public void validarNomeTitular(String nome) {
        if (!nome.matches(NOME_TITULAR_REGEX)) {
            throw new NomeInvalidoException();
        }
    }

    public void validarSenhaConta(String senha) {
        if (!senha.matches(SENHA_REGEX)) {
            throw new SenhaInvalidaException();
        }
    }

}
