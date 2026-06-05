class DeveloperBot extends ChatBot {

    public void loadResponses() {
        responses.put("hello", "Hello Developer!");
        responses.put("java", "Keep practicing OOP!");
        responses.put("bug", "Debug step by step.");
        responses.put("bye", "Happy coding!");
    }
}