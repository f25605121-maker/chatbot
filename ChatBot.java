import java.util.HashMap;

abstract class ChatBot {
    protected HashMap<String, String> responses = new HashMap<>();

    public abstract void loadResponses();

    public String replyText(String input) throws CustomExceptions.UnknownCommandException {
        String res = responses.get(input.toLowerCase());

        if (res == null) {
            throw new CustomExceptions.UnknownCommandException("Command not found");
        }

        return res;
    }
}