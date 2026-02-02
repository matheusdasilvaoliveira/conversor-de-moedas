package modelos;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ConsultaApi {
    private final String baseUrl = "https://v6.exchangerate-api.com/v6/443403ef446e582b56d11493/pair/";
    private final HttpClient client = HttpClient.newHttpClient();
    
    public double consultarMoeda(String siglaMoedaEntrada, String siglaMoedaSaida) throws IOException, InterruptedException {
        String url = baseUrl + siglaMoedaEntrada + "/" + siglaMoedaSaida;
        double valorConvertido = 0.0;

        try {
            String json = chamaApi(url);
            valorConvertido = Double.parseDouble(transformaJsonEmMoeda(json).conversion_rate());
        } catch(NumberFormatException e) {
            e.printStackTrace();
        }
        return valorConvertido;
    }

    private String chamaApi(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(url))
        .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();
        return json;
    }

    private ConversaoExchangeRate transformaJsonEmMoeda(String json) {
        Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

        return gson.fromJson(json, ConversaoExchangeRate.class);
    }
}
