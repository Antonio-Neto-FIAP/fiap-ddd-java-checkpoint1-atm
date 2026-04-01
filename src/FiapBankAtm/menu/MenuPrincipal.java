package FiapBankAtm.menu;

import FiapBankAtm.entity.Conta;
import FiapBankAtm.entity.Cor;
import FiapBankAtm.exceptions.OpcaoInvalidaException;
import FiapBankAtm.exceptions.ValorInvalidoException;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuPrincipal {

    private Scanner sc = new Scanner(System.in);
    private Conta conta;

    private Boolean voltar = false;

    public MenuPrincipal(Conta conta) {
        this.conta = conta;
    }

    public void mostrarMenu() {
        System.out.println("==== FIAP BANK ATM - BEM VINDO " + conta.getPrimeiroNomeTitular() + " ====" + "\n" +
                "[ 1 ] - VER SALDO" + "\n" +
                "[ 2 ] - DEPOSITAR" + "\n" +
                "[ 3 ] - SACAR" + "\n" +
                "[ 4 ] - VER HISTORICO DE TRANSACOES" + "\n" +
                "[ 0 ] - SAIR DA CONTA");
        System.out.print(">>> ");
        try {
            int escolha = sc.nextInt(); sc.nextLine();
            gerenciarEscolha(escolha);
        } catch (InputMismatchException ex) {
            System.out.println(new OpcaoInvalidaException().getMessage()); sc.nextLine();
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void gerenciarEscolha(int escolha) {
        switch (escolha) {
            case 1:
                verSaldo();
                break;
            case 2:
                depositar();
                break;
            case 3:
                sacar();
                break;
            case 4:
                historico();
                break;
            case 0:
                voltar = true;
                break;
            default:
                throw new OpcaoInvalidaException();
        }
    }

    private void verSaldo() {
        System.out.println("==== FIAP BANK ATM - BEM VINDO " + conta.getPrimeiroNomeTitular() + " ====");
        System.out.printf(Cor.AMARELO.getCodigo() + "O saldo atual de " + conta.getTitular() + " é de R$ %.2f%n" + Cor.RESET.getCodigo(), conta.getSaldo());
    }

    private void depositar() {
        System.out.println("==== FIAP BANK ATM - BEM VINDO " + conta.getPrimeiroNomeTitular() + " ====");
        System.out.print("Digite o valor que quer depositar: ");
        try {
            double valor = sc.nextDouble(); sc.nextLine();
            conta.depositar(BigDecimal.valueOf(valor));
            System.out.println(Cor.VERDE.getCodigo() + "Valor depositado com sucesso!" + Cor.RESET.getCodigo());
        } catch (InputMismatchException ex) {
            System.out.println(new ValorInvalidoException().getMessage());
            sc.nextLine();
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void sacar() {
        System.out.println("==== FIAP BANK ATM - BEM VINDO " + conta.getPrimeiroNomeTitular() + " ====");
        System.out.print("Digite o valor que quer sacar: ");
        try {
            double valor = sc.nextDouble(); sc.nextLine();
            conta.sacar(BigDecimal.valueOf(valor));
            System.out.println(Cor.VERDE.getCodigo() + "Valor sacado com sucesso!" + Cor.RESET.getCodigo());
        } catch (InputMismatchException ex) {
            System.out.println(new ValorInvalidoException().getMessage());
            sc.nextLine();
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void historico() {
        System.out.println("==== FIAP BANK ATM - BEM VINDO " + conta.getPrimeiroNomeTitular() + " ====");
        if (conta.getHistorico().isEmpty()) {
            System.out.println(Cor.AMARELO.getCodigo() + "Nenhuma transacao realizada." + Cor.RESET.getCodigo());
        } else {
            System.out.println("Data\t\t\t\t\t\t | Tipo de transacao | Valor");
            conta.getHistorico().forEach(System.out::println);
        }
    }

    public Boolean getVoltar() {
        return voltar;
    }
}
