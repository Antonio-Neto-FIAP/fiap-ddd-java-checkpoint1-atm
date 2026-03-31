package FiapBankAtm.exceptions;

public class CpfInvalidoException extends BaseException {
    public CpfInvalidoException() {
        super("CPF Inválido. O CPF Deve Possuir Somente 11 Números Sem Letras (ex: 123.456.789.00).");
    }
}
