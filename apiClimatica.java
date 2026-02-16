import org.json.JSONObject;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ApiClimatica {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o nome da cidade: ");
        String cidade = scanner.nextLine();

        try {
            String dadosClimaticos = getDadosClimaticos(cidade);

            if (dadosClimaticos.contains("\"code\":1006")) {
                System.out.println("Localização não encontrada. Tente novamente.");
            } else {
                imprimirDadosClimaticos(dadosClimaticos);
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        scanner.close();
    }

    public static String getDadosClimaticos(String cidade) throws Exception {

        String apikey = Files.readString(Paths.get("api-key.txt")).trim();

        String cidadeFormatada = URLEncoder.encode(cidade, StandardCharsets.UTF_8);

        String apiUrl = "http://api.weatherapi.com/v1/current.json?key="
                + apikey + "&q=" + cidadeFormatada;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .build();

        HttpClient client = HttpClient.newHttpClient();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    public static void imprimirDadosClimaticos(String dados) {

        JSONObject dadosJson = new JSONObject(dados);

        JSONObject location = dadosJson.getJSONObject("location");
        JSONObject current = dadosJson.getJSONObject("current");

        String cidade = location.getString("name");
        String pais = location.getString("country");

        String condicaoTempo = current
                .getJSONObject("condition")
                .getString("text");

        int umidade = current.getInt("humidity");
        float velocidadeVento = current.getFloat("wind_kph");
        float pressaoAtmosferica = current.getFloat("pressure_mb");
        float sensacaoTermica = current.getFloat("feelslike_c");
        float temperaturaAtual = current.getFloat("temp_c");

        String dataHoraString = current.getString("last_updated");

        System.out.println("\nInformações Meteorológicas para " + cidade + ", " + pais);
        System.out.println("Data e Hora: " + dataHoraString);
        System.out.println("Temperatura Atual: " + temperaturaAtual + "°C");
        System.out.println("Sensação Térmica: " + sensacaoTermica + "°C");
        System.out.println("Condição do Tempo: " + condicaoTempo);
        System.out.println("Umidade: " + umidade + "%");
        System.out.println("Velocidade do Vento: " + velocidadeVento + " km/h");
        System.out.println("Pressão Atmosférica: " + pressaoAtmosferica + " mb");
    }
}
