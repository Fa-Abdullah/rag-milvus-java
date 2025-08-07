import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String apiKey = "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"; // ضع هنا OpenRouter API Key

        Document doc = new Document("enviroment.txt");
        RagEngine rag = new RagEngine(doc);
        OpenRouterService openrouter = new OpenRouterService();

        System.out.print("Ask your question: ");
        String userQuestion = scanner.nextLine();

        String context = rag.retrieve(userQuestion);

        System.out.println("\n[Context from document]:\n" + context);

        String answer = openrouter.askGemma(context, userQuestion, apiKey);

        System.out.println("\n[Gemma Answer]:\n" + answer);
    }
}