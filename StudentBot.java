class StudentBot extends ChatBot {

    public void loadResponses() {
        responses.put("hello", "Hi Student!");
        responses.put("study", "Focus on your exams!");
        responses.put("help", "Use notes and practice regularly.");
        responses.put("bye", "Good luck!");
    }
}