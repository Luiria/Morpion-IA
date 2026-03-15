import java.net.http.*;
import java.net.*;
import java.io.IOException;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Service chargé d'envoyer un prompt à une IA générative
 * et de récupérer sa réponse sous forme de texte.
 * L’implémentation utilise l’API Groq compatible OpenAI.
 */
public class IAService implements IAServiceInterface {

    // Clé API (à remplacer)
    private static final Dotenv dotenv = Dotenv.load();
    private static final String API_KEY = dotenv.get("API_KEY");

    /**
     * Envoie un prompt à l’IA et renvoie la réponse brute.
     * 
     * @param prompt Le texte que l'on envoie à l'IA
     * @return La réponse JSON complète produite par l’API
     */
    @Override
    public String askAi(String prompt) throws IOException, InterruptedException {
        // Construction manuelle du JSON envoyé à l’API.
        // Le champ "content" doit être échappé pour rester valide.
        String json = "{"
                + "\"model\": \"openai/gpt-oss-20b\"," // Modèle utilisé
                + "\"messages\": [" // Format type ChatGPT
                + "    {\"role\": \"user\", \"content\": \""
                + escapeJson(prompt)
                + "\"}"
                + "]"
                + "}";

        // Construction de la requête HTTP envoyée à Groq
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.groq.com/openai/v1/chat/completions"))
                .header("Content-Type", "application/json") // On envoie du JSON
                .header("Authorization", "Bearer " + API_KEY) // Authentification
                .POST(HttpRequest.BodyPublishers.ofString(json)) // Corps de la requête
                .build();

        // Création d'un client HTTP
        HttpClient client = HttpClient.newHttpClient();

        // Envoi de la requête et récupération de la réponse sous forme de texte
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Renvoie uniquement le corps JSON de la réponse
        return response.body();
    }

    /**
     * Échappe les caractères dangereux pour garantir un JSON valide.
     * Indispensable car le prompt peut contenir des guillemets ou des retours à la
     * ligne.
     */
    public static String escapeJson(String s) {
        return s.replace("\\", "\\\\") // Échappe les backslashes
                .replace("\"", "\\\"") // Échappe les guillemets
                .replace("\n", "\\n"); // Remplace les retours à la ligne
    }
}