package controller;

import service.CurrencyService;

public class CurrencyController {
    private final CurrencyService currencyService =  new CurrencyService();
    public String fromCurrency(String currency, Double amount) {
        return currencyService.fromCurrency(currency, amount);
    }
    public String toCurrency(String currency, Double amount) {
        return currencyService.toCurrency(currency, amount);
    }

    public String oldCurrencyRate(String currency, String date) {
        return currencyService.oldCurrencyRate(currency, date);
    }
}
