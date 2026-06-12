import java.awt.event.*;
import javax.swing.*;

public class PasswordCheckGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Password Strength Checker");

        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel label = new JLabel("Enter Password:");
        label.setBounds(20, 20, 120, 25);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(150, 20, 250, 25);

        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(150, 50, 150, 20);

        showPassword.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (showPassword.isSelected()) {
                    passwordField.setEchoChar((char) 0);
                } else {
                    passwordField.setEchoChar('*');
                }
            }
        });

        JButton checkButton = new JButton("Check Password");
        checkButton.setBounds(80, 85, 150, 30);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(260, 85, 100, 30);

        JTextArea resultArea = new JTextArea();
        resultArea.setBounds(20, 130, 440, 230);
        resultArea.setEditable(false);

        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String password = new String(passwordField.getPassword());

                String[] commonPasswords = {
                    "password",
                    "password123",
                    "12345678",
                    "qwerty",
                    "admin"
                };

                String result = "";

                // Blank spaces
                if (password.contains(" ")) {
                    result = "Password contains blank spaces.";
                }

                // Length validation
                else if (password.length() < 8) {
                    result = "Password is too short.";
                }

                else if (password.length() > 20) {
                    result = "Password exceeds maximum length.";
                }

                else {

                    // Common password detection
                    boolean common = false;

                    for (String p : commonPasswords) {
                        if (password.equalsIgnoreCase(p)) {
                            common = true;
                            break;
                        }
                    }

                    if (common) {
                        result = "WARNING: Common password detected!";
                    }

                    else {

                        boolean upper = false;
                        boolean lower = false;
                        boolean digit = false;
                        boolean special = false;

                        for (int i = 0; i < password.length(); i++) {

                            char ch = password.charAt(i);

                            if (Character.isUpperCase(ch)) {
                                upper = true;
                            }

                            else if (Character.isLowerCase(ch)) {
                                lower = true;
                            }

                            else if (Character.isDigit(ch)) {
                                digit = true;
                            }

                            else if ((ch >= 33 && ch <= 47) ||
                                     (ch >= 58 && ch <= 64) ||
                                     (ch >= 91 && ch <= 96) ||
                                     (ch >= 123 && ch <= 126)) {

                                special = true;
                            }
                        }

                        int score = 0;

                        if (lower) score++;
                        if (upper) score++;
                        if (digit) score++;
                        if (special) score++;

                        // Strength Classification
                        if (score == 4) {
                            result += "Password is Strong. Verified.\n";
                        }

                        else if (score == 3) {
                            result += "Password is Medium.\n";
                        }

                        else if (score == 2) {
                            result += "Password is Weak.\n";
                        }

                        else {
                            result += "Password is Very Weak.\n";
                        }

                        result += "Password Strength Score: "
                                + score + "/4\n\n";

                        // Suggestions
                        if (score != 4) {

                            result += "Suggestions:\n";

                            if (!upper) {
                                result += "- Add at least one uppercase letter.\n";
                            }

                            if (!lower) {
                                result += "- Add at least one lowercase letter.\n";
                            }

                            if (!digit) {
                                result += "- Add at least one digit.\n";
                            }

                            if (!special) {
                                result += "- Add at least one special character.\n";
                            }
                        }
                    }
                }

                resultArea.setText(result);
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                passwordField.setText("");
                resultArea.setText("");
                showPassword.setSelected(false);
                passwordField.setEchoChar('*');
            }
        });

        frame.add(label);
        frame.add(passwordField);
        frame.add(showPassword);
        frame.add(checkButton);
        frame.add(clearButton);
        frame.add(resultArea);

        frame.setVisible(true);
    }
}