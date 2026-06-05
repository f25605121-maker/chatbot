import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class ChatBotGUI extends JFrame {
    private final UserManager userManager = new UserManager();
    private final ChatHistory history = new ChatHistory();
    private final Quiz quiz = new Quiz();

    private User loggedUser;
    private ChatBot activeBot;

    private final JTextArea chatArea = new JTextArea();
    private final JTextField messageField = new JTextField();
    private final JButton sendButton = new JButton("Send");
    private final JButton quizButton = new JButton("Quiz");

    private final JTextField nameField = new JTextField();
    private final JTextField ageField = new JTextField();
    private final JComboBox<String> roleBox = new JComboBox<>(new String[] {"Student", "Teacher", "Developer"});
    private final JPasswordField passwordField = new JPasswordField();

    private final JTextField loginNameField = new JTextField();
    private final JPasswordField loginPasswordField = new JPasswordField();

    public ChatBotGUI() {
        setTitle("ChatBot Studio");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(new EmptyBorder(18, 20, 14, 20));
        header.setBackground(new Color(20, 33, 61));

        JLabel title = new JLabel("ChatBot Studio", SwingConstants.LEFT);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Register, log in, chat, and take the quiz.");
        subtitle.setForeground(new Color(220, 228, 238));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(title, BorderLayout.NORTH);
        titlePanel.add(subtitle, BorderLayout.SOUTH);
        header.add(titlePanel, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        JPanel main = new JPanel(new BorderLayout(16, 16));
        main.setBorder(new EmptyBorder(16, 16, 16, 16));
        main.setBackground(new Color(243, 246, 250));

        JPanel authPanel = new JPanel(new GridBagLayout());
        authPanel.setBackground(Color.WHITE);
        authPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 236)),
                new EmptyBorder(16, 16, 16, 16)));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.gridx = 0;
        c.gridy = 0;

        JLabel registerLabel = new JLabel("Register");
        registerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        authPanel.add(registerLabel, c);

        addFormRow(authPanel, c, "Name", nameField, 1);
        addFormRow(authPanel, c, "Age", ageField, 2);
        addFormRow(authPanel, c, "Role", roleBox, 3);
        addFormRow(authPanel, c, "Password", passwordField, 4);

        JButton registerButton = new JButton("Create Account");
        registerButton.addActionListener(e -> registerUser());
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 2;
        authPanel.add(registerButton, c);

        JLabel loginLabel = new JLabel("Login");
        loginLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        c.gridy = 6;
        authPanel.add(loginLabel, c);

        addFormRow(authPanel, c, "Name", loginNameField, 7);
        addFormRow(authPanel, c, "Password", loginPasswordField, 8);

        JButton loginButton = new JButton("Log In");
        loginButton.addActionListener(e -> loginUser());
        c.gridy = 9;
        authPanel.add(loginButton, c);

        JPanel chatPanel = new JPanel(new BorderLayout(10, 10));
        chatPanel.setBackground(Color.WHITE);
        chatPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 236)),
                new EmptyBorder(16, 16, 16, 16)));

        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chatArea.setBackground(new Color(250, 252, 255));
        chatArea.setBorder(new EmptyBorder(8, 8, 8, 8));

        chatPanel.add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel composer = new JPanel(new BorderLayout(8, 8));
        composer.setOpaque(false);
        messageField.setEnabled(false);
        sendButton.setEnabled(false);
        quizButton.setEnabled(false);

        sendButton.addActionListener(e -> sendMessage());
        quizButton.addActionListener(e -> runQuiz());
        messageField.addActionListener(e -> sendMessage());

        composer.add(messageField, BorderLayout.CENTER);
        JPanel actionButtons = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        actionButtons.setOpaque(false);
        actionButtons.add(quizButton);
        actionButtons.add(sendButton);
        composer.add(actionButtons, BorderLayout.EAST);
        chatPanel.add(composer, BorderLayout.SOUTH);

        main.add(authPanel, BorderLayout.WEST);
        main.add(chatPanel, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        appendBotLine("Welcome. Register on the left, then log in to start chatting.");
    }

    private void addFormRow(JPanel panel, GridBagConstraints c, String labelText, Component field, int row) {
        GridBagConstraints labelConstraints = (GridBagConstraints) c.clone();
        labelConstraints.gridy = row;
        labelConstraints.gridwidth = 1;
        labelConstraints.weightx = 0.35;
        panel.add(new JLabel(labelText), labelConstraints);

        GridBagConstraints fieldConstraints = (GridBagConstraints) c.clone();
        fieldConstraints.gridy = row;
        fieldConstraints.gridx = 1;
        fieldConstraints.weightx = 0.65;
        panel.add(field, fieldConstraints);
    }

    private void registerUser() {
        try {
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();
            String role = (String) roleBox.getSelectedItem();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || ageText.isEmpty() || password.isEmpty()) {
                throw new CustomExceptions.EmptyInputException("Please fill in all registration fields.");
            }

            int age = Integer.parseInt(ageText);
            if (age < 1 || age > 120) {
                throw new CustomExceptions.InvalidAgeException("Age must be between 1 and 120.");
            }

            if (role == null) {
                throw new CustomExceptions.InvalidRoleException("Select a valid role.");
            }

            User user = new User(name, age, role, password);
            userManager.register(user);
            loginNameField.setText(name);
            appendBotLine("Account created for " + name + ". You can log in now.");
            JOptionPane.showMessageDialog(this, "Registration successful.", "Registered", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            showError("Age must be a number.");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void loginUser() {
        String name = loginNameField.getText().trim();
        String password = new String(loginPasswordField.getPassword());

        if (name.isEmpty() || password.isEmpty()) {
            showError("Enter both login name and password.");
            return;
        }

        User user = userManager.login(name, password);
        if (user == null) {
            showError("Login failed. Check your name and password.");
            return;
        }

        loggedUser = user;
        activeBot = createBot(user.getRole());
        activeBot.loadResponses();

        messageField.setEnabled(true);
        sendButton.setEnabled(true);
        quizButton.setEnabled(true);

        appendBotLine("Welcome " + loggedUser.getName() + " (" + loggedUser.getRole() + ").");
        appendBotLine("Type hello, study, help, class, students, java, or bug depending on your role.");
    }

    private ChatBot createBot(String role) {
        if (role.equalsIgnoreCase("Student")) {
            return new StudentBot();
        }

        if (role.equalsIgnoreCase("Teacher")) {
            return new TeacherBot();
        }

        return new DeveloperBot();
    }

    private void sendMessage() {
        if (activeBot == null) {
            showError("Log in first.");
            return;
        }

        String input = messageField.getText().trim();
        if (input.isEmpty()) {
            showError("Type a message first.");
            return;
        }

        messageField.setText("");
        appendUserLine(input);

        String botResponse;

        if (input.equalsIgnoreCase("quiz")) {
            runQuiz();
            botResponse = "Quiz finished.";
        } else if (input.equalsIgnoreCase("bye")) {
            botResponse = botFarewell();
        } else {
            try {
                botResponse = activeBot.replyText(input);
            } catch (CustomExceptions.UnknownCommandException ex) {
                botResponse = "I don't understand.";
            }
        }

        appendBotLine(botResponse);
        history.saveConversation("User: " + input, "Bot: " + botResponse);

        if (input.equalsIgnoreCase("bye")) {
            dispose();
            System.exit(0);
        }
    }

    private void runQuiz() {
        if (loggedUser == null) {
            showError("Log in first.");
            return;
        }

        quiz.startQuiz(this);
        appendBotLine("Quiz finished.");
    }

    private String botFarewell() {
        if (loggedUser == null) {
            return "Bye!";
        }

        if (loggedUser.getRole().equalsIgnoreCase("Student")) {
            return "Good luck!";
        }

        if (loggedUser.getRole().equalsIgnoreCase("Teacher")) {
            return "Have a nice day!";
        }

        return "Happy coding!";
    }

    private void appendUserLine(String text) {
        chatArea.append("You: " + text + "\n");
    }

    private void appendBotLine(String text) {
        chatArea.append("Bot: " + text + "\n");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}