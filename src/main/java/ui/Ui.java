package ui;

import controller.CurrencyController;

import java.util.Scanner;

public class Ui {
    private final CurrencyController controller =  new CurrencyController();
    Scanner scanner = new Scanner(System.in);
    public void start() throws Exception{
        while (true) {
            switch (menu()) {
                case 1 -> {
                    toCurrency();
                }
                case 2 -> {
                    fromCurrency();
                }
                case 3 -> {
                    oldCurrencyRate();
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid menu");
            }
        }
    }

    private void oldCurrencyRate() {
        System.out.print("Please enter the currency: (USD, EUR, RUB, ...)");
        String currency = scanner.next();
        System.out.print("Enter date: (ddMMyyyy)");
        String date = scanner.next();

        String response = controller.oldCurrencyRate(currency.toUpperCase(), date);
        System.out.println(response);
    }

    private void fromCurrency() {
        System.out.print("Please enter your currency : ");
        String currency = scanner.next();
        System.out.print("Please enter your amount : ");
        Double amount = scanner.nextDouble();
        String response = controller.fromCurrency(currency.toUpperCase(), amount);
        System.out.println(response);
    }

    private void toCurrency() {
        System.out.print("Enter currency : (USD, EUR, RUB ...)");
        String currency = scanner.next();
        System.out.print("Enter amount :: ");
        Double amount = scanner.nextDouble();
        String response = controller.toCurrency(currency.toUpperCase(), amount);
        System.out.println(response);
    }

    private int menu(){
        System.out.print("""
                Bo'limni tanlang:
                1. UZS -> Valyuta
                2. Valyuta -> UZS
                3. Old currency rate
                0. Exit
                Enter menu:\s
               \s""");
        return scanner.nextInt();
    }
}
