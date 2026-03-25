import javax.swing.*;
import java.sql.*;

public class Leaderboard extends JFrame {

    JTextArea area;

    public Leaderboard() {
        setTitle("Leaderboard");
        setSize(300,300);

        area = new JTextArea();
        add(new JScrollPane(area));

        loadData();

        setVisible(true);
    }

    void loadData() {
        try {
            Connection conn = DBConnection.connect();

            String sql = "SELECT username, score FROM results ORDER BY score DESC";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {
                area.append(rs.getString("username") + " : " + rs.getInt("score") + "\n");
            }



        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
