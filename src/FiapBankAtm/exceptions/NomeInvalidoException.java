package FiapBankAtm.exceptions;

public class NomeInvalidoException extends BaseException {
    public NomeInvalidoException() {
        super("Nome Inválido. O Nome Precisa Ter Ao Menos Um Sobrenome E Deve Conter Apenas Letras.");
    }
}
