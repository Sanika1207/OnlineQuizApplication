import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public Login() {
        setTitle("Login");
        setSize(300,200);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20,20,80,25);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(100,20,150,25);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20,60,80,25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(100,60,150,25);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(80,100,100,30);
        add(loginBtn);

        loginBtn.addActionListener(e -> loginUser());

        setVisible(true);
    }

    void loginUser() {
        try {
            Connection conn = DBConnection.connect();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, userField.getText());
            pst.setString(2, new String(passField.getPassword()));

            ResultSet rs = pst.executeQuery();

            if(rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");

                // ✅ PASS USERNAME TO QUIZ
                new Quiz(userField.getText());

                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
            }

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e);
        }
    }
}