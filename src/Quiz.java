import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Quiz extends JFrame {

    int score = 0;

    public Quiz(String username) {

        setTitle("Quiz");
        setSize(400,300);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel question = new JLabel("1. Java is?");
        question.setBounds(20,20,200,25);
        add(question);

        JRadioButton opt1 = new JRadioButton("Programming Language");
        opt1.setBounds(20,60,200,25);
        add(opt1);

        JRadioButton opt2 = new JRadioButton("Animal");
        opt2.setBounds(20,90,200,25);
        add(opt2);

        ButtonGroup bg = new ButtonGroup();
        bg.add(opt1);
        bg.add(opt2);

        JButton submit = new JButton("Submit");
        submit.setBounds(50,140,100,30);
        add(submit);

        JButton leaderboardBtn = new JButton("Leaderboard");
        leaderboardBtn.setBounds(200,140,120,30);
        add(leaderboardBtn);

        // 🔥 BUTTON ACTION
        submit.addActionListener(e -> {

            System.out.println("BUTTON CLICKED");  // DEBUG

            if(opt1.isSelected()) {
                score++;
            }

            try {
                Connection conn = DBConnection.connect();

                String sql = "INSERT INTO results(username, score) VALUES(?,?)";
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setString(1, "testUser");
                pst.setInt(2, score);

                pst.executeUpdate();

                System.out.println("DATA INSERTED");  // DEBUG

                pst.close();
                conn.close();

            } catch(Exception ex) {
                System.out.println("ERROR: " + ex);
            }

            JOptionPane.showMessageDialog(this, "Score: " + score);
        });

        leaderboardBtn.addActionListener(e -> new Leaderboard());

        setVisible(true);
    }
}