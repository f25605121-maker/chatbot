import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ChatHistory {

    public void save(String text) {
        try {
            Path desktopFile = Path.of(System.getProperty("user.home"), "Desktop", "chat_history.txt");
            Files.writeString(
                    desktopFile,
                    text + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Error saving history");
        }
    }

    public void saveConversation(String userText, String botText) {
        save(userText);
        save(botText);
        save("");
    }
}