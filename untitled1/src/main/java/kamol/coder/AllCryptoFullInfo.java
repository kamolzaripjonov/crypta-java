package kamol.coder;

import java.net.http.*;
import java.net.URI;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.util.List;
import java.util.Map;

public class AllCryptoFullInfo {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        Gson gson = new Gson();

        int page = 1;
        int perPage = 250; // maksimal qiymat
        boolean hasData = true;

        while (hasData) {
            String url = String.format(
                    "https://api.coingecko.com/api/v3/coins/markets" +
                            "?vs_currency=usd&order=market_cap_desc&per_page=%d&page=%d&sparkline=false&price_change_percentage=24h,7d",
                    perPage, page
            );

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(url))
                    .GET()
                    .build();

            String response = client.send(request, HttpResponse.BodyHandlers.ofString()).body();

            List<Map<String, Object>> coinsData = gson.fromJson(
                    response, new TypeToken<List<Map<String, Object>>>() {
                    }.getType()
            );

            if (coinsData.isEmpty()) {
                hasData = false;
            } else {
                for (Map<String, Object> coin : coinsData) {
                    System.out.println("Name: " + coin.get("name"));
                    System.out.println("Symbol: " + coin.get("symbol"));
                    System.out.println("Price: $" + coin.get("current_price"));
                    System.out.println("Market Cap: $" + coin.get("market_cap"));
                    System.out.println("24h Change: " + coin.get("price_change_percentage_24h") + "%");
                    System.out.println("7d Change: " + coin.get("price_change_percentage_7d_in_currency") + "%");
                    System.out.println("Total Supply: " + coin.get("total_supply"));
                    System.out.println("Circulating Supply: " + coin.get("circulating_supply"));
                    System.out.println("Volume: $" + coin.get("total_volume"));
                    System.out.println("Rank: " + coin.get("market_cap_rank"));
                    System.out.println("-----------------------------------");
                }
                page++;
            }
        }
    }
}
