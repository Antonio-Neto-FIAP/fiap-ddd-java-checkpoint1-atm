package FiapBankAtm.exceptions;

public class CpfNaoEncontradoException extends BaseException {
    public CpfNaoEncontradoException() {
        super("CPF Não Encontrado. Não Existe Conta Com Esse CPF.");
    }
}
