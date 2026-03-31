package FiapBankAtm.exceptions;

public class CpfJaCadastradoException extends BaseException {
    public CpfJaCadastradoException() {
        super("Esse CPF Já Está Sendo Usado.");
    }
}
