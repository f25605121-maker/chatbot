import java.util.Scanner;
import java.awt.Component;
import javax.swing.JOptionPane;

public class Quiz {

    public void startQuiz(Component parent) {
        int score = 0;

        String a1 = JOptionPane.showInputDialog(parent, "Q1: OOP stands for?");
        if (a1 != null && a1.trim().equalsIgnoreCase("object oriented programming")) {
            score++;
        }

        String a2 = JOptionPane.showInputDialog(parent, "Q2: Java is ___?");
        if (a2 != null && a2.trim().equalsIgnoreCase("object oriented")) {
            score++;
        }

        JOptionPane.showMessageDialog(parent, "Your Score: " + score + "/2", "Quiz Result", JOptionPane.INFORMATION_MESSAGE);
    }
}