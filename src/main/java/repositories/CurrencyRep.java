package repositories;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import dto.Currency;
import java.io.File;
import java.io.IOException;
import java.net.ConnectException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class CurrencyRep {
    private final File file = new File("currencies.json");
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Gson gson = new Gson();
    public CurrencyRep() {
        try {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create("https://cbu.uz/uz/arkhiv-kursov-valyut/json/"))
                .build();

        HttpResponse<String> response = null;

            response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();
            List<Currency> currencies = gson.fromJson(body, new TypeToken<List<Currency>>() {}.getType());
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File("currencies.json"), currencies);
        } catch (ConnectException e){
            System.out.println("Connection lost!");
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Currency> getCurrencies() {
        try {
            return objectMapper.readValue(
                    new File("currencies.json"),
                    new TypeReference<List<Currency>>() {}
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
