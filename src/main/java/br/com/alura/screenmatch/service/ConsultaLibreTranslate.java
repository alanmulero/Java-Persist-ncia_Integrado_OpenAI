
package br.com.alura.screenmatch.service;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaLibreTranslate {

    public static String obterTraducao(String texto) {

        String json = """
                {
                    "q": "%s",
                    "source": "en",
                    "target": "pt"
                }
                """.formatted(texto.replace("\"", "\\\""));

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:5000/translate"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        try {

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();

            RespostaTraducao resposta =
                    gson.fromJson(response.body(), RespostaTraducao.class);

            return resposta.translatedText();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao consultar o LibreTranslate", e);
        }
    }

    public record RespostaTraducao(String translatedText) {
    }
}

