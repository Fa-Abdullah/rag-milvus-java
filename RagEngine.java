public class RagEngine {
    Document doc;

    public RagEngine(Document doc) {
        this.doc = doc;
    }

    public String retrieve(String query) {
        String[] paragraphs = doc.content.split("(\r?\n){2,}");
        for (String para : paragraphs) {
            if (para.toLowerCase().contains(query.toLowerCase())) {
                return para.trim();
            }
        }
        return paragraphs.length > 0 ? paragraphs[0].trim() : "";
    }
}