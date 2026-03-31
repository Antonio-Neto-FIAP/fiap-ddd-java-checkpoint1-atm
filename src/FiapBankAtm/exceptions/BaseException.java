package FiapBankAtm.exceptions;

import FiapBankAtm.entity.Cor;

public class BaseException extends RuntimeException {
    public BaseException(String message) {
        super(Cor.VERMELHO.getCodigo() + message + Cor.RESET.getCodigo());
    }
}
