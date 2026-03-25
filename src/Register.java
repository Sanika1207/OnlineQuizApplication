import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Register extends JFrame {

    JTextField userField;
    JPasswordField passField;
    JButton registerBtn;

    public Register() {
        setTitle("Register");
        setSize(300,200);
        setLayout(null);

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

        registerBtn = new JButton("Register");
        registerBtn.setBounds(80,100,100,30);
        add(registerBtn);

        registerBtn.addActionListener(e -> registerUser());

        setVisible(true);
    }

    void registerUser() {
        try {
            Connection conn = DBConnection.connect();

            String sql = "INSERT INTO users(username, password) VALUES(?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, userField.getText());
            pst.setString(2, new String(passField.getPassword()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registered Successfully!");

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e);
        }
    }
}
