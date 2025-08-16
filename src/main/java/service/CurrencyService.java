package service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import dto.Currency;
import repositories.CurrencyRep;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CurrencyService {
    private final CurrencyRep repository = new CurrencyRep();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Gson gson = new Gson();

    public String fromCurrency(String currency, Double amount) {
        if (amount == null || amount < 0) {
            throw new IllegalArgumentException("Amount is negative");
        }
        if (currency == null || currency.isEmpty()) {
            throw new IllegalArgumentException("currency is null or empty");
        }
        dto.Currency cur = repository.getCurrencies().stream()
                .filter(c -> c.getCcy().equals(currency))
                .findFirst()
                .orElse(null);
        if (cur == null) {
            throw new RuntimeException("Currency not found");
        }
        double result = Double.parseDouble(cur.getRate()) * amount;
        return String.format("%.2f", result);
    }

    public String toCurrency(String currency, Double amount) {
        if (amount == null || amount < 0) {
            throw new IllegalArgumentException("Amount is negative");
        }
        if (currency == null || currency.isEmpty()) {
            throw new IllegalArgumentException("currency is null or empty");
        }
        dto.Currency cur = repository.getCurrencies().stream()
                .filter(c -> c.getCcy().equals(currency))
                .findFirst()
                .orElse(null);
        if (cur == null) {
            throw new RuntimeException("Currency not found");
        }
        double result = amount / Double.parseDouble(cur.getRate());
        return String.format("%.2f", result);
    }

    public String oldCurrencyRate(String currency, String date) {
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("ddMMyyyy");
        String dateC = LocalDate.parse(date, formatter1).toString();

        String json = "https://cbu.uz/uz/arkhiv-kursov-valyut/json/all/";
        StringBuilder builder = new StringBuilder();
        builder.append(json);
        builder.append(dateC);
        builder.append("/");
        try {
        json = builder.toString();
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(json))
                .build();
        HttpResponse<String> response = null;

            response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();
            List<Currency> currencies = gson.fromJson(body, new TypeToken<List<Currency>>() {}.getType());
            Currency curr = currencies.stream()
                    .filter(c -> c.getCcy().equals(currency))
                    .findFirst()
                    .orElse(null);
            return  curr.getRate();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
