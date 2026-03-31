package FiapBankAtm.exceptions;

public class SenhaInvalidaException extends BaseException {
    public SenhaInvalidaException() {
        super("Senha Inválida. A Senha Deve Conter Ao Menos 8 Caracteres, Dentre eles 1 Letra Maiúscula, 1 Letra Minúscula, 1 Número E Um Caracter Especial.");
    }
}
