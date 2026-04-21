package service;

import model.Product;
import model.ProductRespone;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService{
    private static List<Product> products = new ArrayList<>();

//    private static ObjectMapper mapper = new ObjectMapper();
//    @Override
//    public List<Product> getAll() {
//        return products;
//    }
private static final String API_KEY = "71bf358a335c98ae2869c042002c1e5c";

    private static final HttpClient client =
            HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(5))
                    .build();

    private static final ObjectMapper mapper = new ObjectMapper();


    public ProductRespone getTmdbRequest(String query, int page){
        String url = String.format(
                "https://api.themoviedb.org/3/search/movie?api_key=%s&query=%s&page=%d",
                API_KEY,
                query,
                page
        );
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            return mapper.readValue(response.body(), ProductRespone.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
