package FiapBankAtm;

import FiapBankAtm.menu.MenuInicial;

public class Main {
    public static void main(String[] args) {
        MenuInicial menuInicial = new MenuInicial();
        while (true) menuInicial.mostrarMenu();
    }
}