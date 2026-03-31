package FiapBankAtm.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Transacao {

    private LocalDate data;
    private LocalTime horario;
    private TipoTransacao tipoTransacao;
    private BigDecimal valorTransacao;

    public Transacao(TipoTransacao tipoTransacao, BigDecimal valorTransacao) {
        this.data = LocalDate.now();
        this.horario = LocalTime.now();
        this.tipoTransacao = tipoTransacao;
        this.valorTransacao = valorTransacao;
    }

    @Override
    public String toString() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        return String.format(
                "%s%s\t\t | %s\t\t | R$ %.2f%s",
                tipoTransacao.getCor().getCodigo(),
                data.format(dateFormatter) + " às " + horario.format(timeFormatter),
                tipoTransacao.getNome(),
                valorTransacao,
                Cor.RESET.getCodigo()
        );
    }
}
