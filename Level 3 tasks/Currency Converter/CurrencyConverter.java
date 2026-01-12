import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import org.json.JSONObject;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter base currency (e.g., USD): ");
            String baseCurrency = sc.next().toUpperCase();

            System.out.print("Enter target currency (e.g., INR): ");
            String targetCurrency = sc.next().toUpperCase();

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();

            // 🔑 Replace with your API key
            String apiKey = "YOUR_API_KEY";

            String urlStr = "https://v6.exchangerate-api.com/v6/"
                    + apiKey + "/latest/" + baseCurrency;

            URL url = new URL(urlStr);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream()));

            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // JSON Parsing
            JSONObject json = new JSONObject(response.toString());
            JSONObject rates = json.getJSONObject("conversion_rates");

            double rate = rates.getDouble(targetCurrency);
            double convertedAmount = amount * rate;

            System.out.println("\nConverted Amount:");
            System.out.println(amount + " " + baseCurrency
                    + " = " + convertedAmount + " " + targetCurrency);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
