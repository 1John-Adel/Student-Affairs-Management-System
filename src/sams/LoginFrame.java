package sams;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame extends JFrame {

    private final FileManager fm;

    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame(FileManager fm) {
        this.fm = fm;

        initComponents();

        setTitle("SAMS - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 260);
        setResizable(false);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(loginButton);
        setVisible(true);
    }

    private void initComponents() {
        setLayout(null);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 50, 80, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(130, 50, 220, 28);
        add(emailField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(40, 95, 80, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(130, 95, 220, 28);
        add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(130, 140, 100, 30);
        loginButton.addActionListener(e -> login());
        add(loginButton);

        JLabel hintLabel = new JLabel("Sample accounts, password 1234:");
        hintLabel.setBounds(40, 185, 350, 20);
        add(hintLabel);

        JLabel hintEmailsLabel = new JLabel("admin@uni.edu, doc@uni.edu, std@uni.edu");
        hintEmailsLabel.setBounds(40, 205, 350, 20);
        add(hintEmailsLabel);
    }

    private void login() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        for (User user : fm.users) {
            if (user.login(email, password)) {
                openFrameFor(user);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Wrong email or password.", "Login", JOptionPane.ERROR_MESSAGE);
    }

    private void openFrameFor(User user) {
        if (user instanceof Admin) {
            new AdminFrame(fm, (Admin) user);
        } else if (user instanceof Instructor) {
            new InstructorFrame(fm, (Instructor) user);
        } else if (user instanceof Student) {
            new StudentFrame(fm, (Student) user);
        } else {
            JOptionPane.showMessageDialog(this, "No window for the role: " + user.getRole(), "Login",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        dispose();
    }
}
