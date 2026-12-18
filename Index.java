import javax.swing.*;

public class FSM_password {

    // Accepts a password if it has at least 8 characters, a digit, an uppercase letter, a lowercase letter, and a symbol
    static boolean isAccepted(String s) {
        return s.length() >= 8
                && s.matches(".*[0-9].*")
                && s.matches(".*[A-Z].*")
                && s.matches(".*[a-z].*")
                && s.matches(".*[^A-Za-z0-9].*");
    }

    public static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

        JFrame frame = new JFrame("FSM - Password Checker");
        JTextField input = new JTextField(20);
        JButton check = new JButton("Check");
        JLabel result = new JLabel(" ");

        Runnable run = () -> {
            String s = input.getText();
            result.setText(isAccepted(s) ? "ACCEPTED (strong)" : "REJECTED (weak)");
        };

        check.addActionListener(e -> run.run());
        input.addActionListener(e -> run.run());

        frame.setLayout(new java.awt.FlowLayout());
        frame.add(new JLabel("Password:"));
        frame.add(input);
        frame.add(check);
        frame.add(result);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 120);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}