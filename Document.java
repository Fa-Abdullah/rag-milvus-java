import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Document {
    String content;

    public Document(String fileName) {
        try {
            this.content = new String(Files.readAllBytes(Paths.get(fileName)), "UTF-8");
        } catch (IOException e) {
            this.content = "Could not read the file!";
        }
    }
}