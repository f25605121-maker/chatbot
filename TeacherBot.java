class TeacherBot extends ChatBot {

    public void loadResponses() {
        responses.put("hello", "Hello Teacher!");
        responses.put("class", "Prepare your lecture.");
        responses.put("students", "Guide your students well.");
        responses.put("bye", "Have a nice day!");
    }
}