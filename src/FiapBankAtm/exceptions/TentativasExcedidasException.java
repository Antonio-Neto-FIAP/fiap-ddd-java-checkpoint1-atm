package FiapBankAtm.exceptions;

public class TentativasExcedidasException extends BaseException {
    public TentativasExcedidasException() {
        super("Muitas Tentativas" + "\n" +
                "** ACESSO BLOQUEADO **");
    }
}
