package FiapBankAtm.menu;

import FiapBankAtm.entity.BancoAtm;
import FiapBankAtm.entity.Conta;
import FiapBankAtm.exceptions.CpfNaoEncontradoException;
import FiapBankAtm.exceptions.OpcaoInvalidaException;
import FiapBankAtm.exceptions.SenhaIncorretaException;
import FiapBankAtm.exceptions.TentativasExcedidasException;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

public class MenuInicial {

    private Scanner sc = new Scanner(System.in);
    private BancoAtm banco = new BancoAtm();

    private MenuPrincipal menuPrincipal;

    private int tentativasAcessarConta = 3;

    public void mostrarMenu() {
        System.out.println("==== FIAP BANK ATM - CADASTRO E AUTENTICAÇÃO ====" + "\n" +
                "[ 1 ] - CRIAR CONTA" + "\n" +
                "[ 2 ] - ACESSAR CONTA" + "\n" +
                "[ 0 ] - SAIR");
        System.out.print(">>> ");
        try {
            int escolha = sc.nextInt(); sc.nextLine();
            gerenciarEscolha(escolha);
        } catch (InputMismatchException ex) {
            System.out.println(new OpcaoInvalidaException().getMessage()); sc.nextLine();
        } catch (TentativasExcedidasException ex) {
            System.out.println(ex.getMessage());
            System.exit(1);
        } catch (RuntimeException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void gerenciarEscolha(int escolha) {
        switch (escolha) {
            case 1:
                cadastro();
                break;
            case 2:
                acessarConta();
                break;
            case 0:
                System.exit(1);
                break;
            default:
                throw new OpcaoInvalidaException();
        }
    }

    private void cadastro() {
        System.out.println("==== FIAP BANK ATM - CADASTRO E AUTENTICAÇÃO ====");

        String cpfTitular;
        String nomeTitular;
        String senhaConta;

        while (true) {
            try {
                System.out.print("Digite o CPF do titular da conta: ");
                cpfTitular = sc.nextLine();

                banco.validarCpf(cpfTitular);
                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Digite o nome completo do titular da conta: ");
                nomeTitular = sc.nextLine();

                banco.getValidador().validarNomeTitular(nomeTitular);
                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Digite uma senha forte para a conta: ");
                senhaConta = sc.nextLine();

                banco.getValidador().validarSenhaConta(senhaConta);
                break;
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }
        banco.cadastrarConta(new Conta(nomeTitular, cpfTitular, senhaConta));
    }

    private void acessarConta() {
        System.out.println("==== FIAP BANK ATM - CADASTRO E AUTENTICAÇÃO ====");

        Optional<Conta> conta;
        String cpfTitular;
        String senhaConta;

        while (true) {
            try {
                System.out.print("Digite o CPF do titular da conta: ");
                cpfTitular = sc.nextLine();

                conta = banco.procurarContaPorCpfDoTitular(cpfTitular);
                if (conta.isPresent()) {
                    break;
                } else {
                    throw new CpfNaoEncontradoException();
                }
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        Conta contaEncontrada = conta.get();

        while (tentativasAcessarConta > 0) {
            try {
                System.out.print("Digite a senha da conta: ");
                senhaConta = sc.nextLine();

                boolean senhaCorreta = contaEncontrada.verificarSenhaCorreta(senhaConta);
                if (senhaCorreta) {
                    System.out.println("Acessando conta...");
                    break;
                } else {
                    tentativasAcessarConta -= 1;
                    throw new SenhaIncorretaException();
                }
            } catch (RuntimeException ex) {
                System.out.println(ex.getMessage());
            }
        }

        if (tentativasAcessarConta == 0) {
            throw new TentativasExcedidasException();
        }

        menuPrincipal = new MenuPrincipal(contaEncontrada);
        while (!menuPrincipal.getVoltar()) {
            menuPrincipal.mostrarMenu();
        }
        tentativasAcessarConta = 3;
    }
}
