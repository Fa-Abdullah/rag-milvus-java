import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class OpenRouterService {
    public String askGemma(String context, String question, String apiKey) {
        try {
            URL url = new URL("https://openrouter.ai/api/v1/chat/completions");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);
            conn.setRequestProperty("HTTP-Referer", "https://openrouter.ai");
            conn.setRequestProperty("X-Title", "java-rag-demo");
            conn.setDoOutput(true);

            StringBuilder sb = new StringBuilder();
            sb.append("{");
            sb.append("\"model\": \"google/gemma-3n-e2b-it:free\",");
            sb.append("\"messages\": [");
            sb.append("{\"role\": \"user\", \"content\": ");
            sb.append("\"Context: ").append(escapeJson(context)).append("\\n\\nQuestion: ").append(escapeJson(question)).append("\\n\\nAnswer:\"");
            sb.append("}");
            sb.append("]");
            sb.append("}");

            String jsonInputString = sb.toString();

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int status = conn.getResponseCode();
            InputStream is = (status < 400) ? conn.getInputStream() : conn.getErrorStream();

            StringBuilder response = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, "utf-8"))) {
                String responseLine;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
            }

            String result = response.toString();
            int contentIndex = result.indexOf("\"content\":\"");
            if (contentIndex != -1) {
                int start = contentIndex + 11;
                int end = result.indexOf("\"", start);
                if (end != -1) {
                    return result.substring(start, end).replace("\\n", "\n");
                }
            }
            return result;
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    private String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}