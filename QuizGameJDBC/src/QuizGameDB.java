import java.sql.*;
import java.util.*;

public class QuizGameDB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/quizdb";
        String user = "root";
        String pass = "";  

        int score = 0;

        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            // Fetch questions from DB
            String query = "SELECT * FROM questions";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.print("Enter your name: ");
            String username = sc.nextLine();

            int qNo = 1;

            while (rs.next()) {
                System.out.println("\nQ" + qNo + ": " + rs.getString("question"));
                System.out.println("A) " + rs.getString("optionA"));
                System.out.println("B) " + rs.getString("optionB"));
                System.out.println("C) " + rs.getString("optionC"));
                System.out.println("D) " + rs.getString("optionD"));

                System.out.print("Your Answer: ");
                char ans = Character.toUpperCase(sc.next().charAt(0));

                char correct = rs.getString("correct").charAt(0);
                if (ans == correct)
                    score++;

                qNo++;
            }

            // Store result in DB
            String insert = "INSERT INTO results(username, score) VALUES(?, ?)";
            PreparedStatement ps2 = con.prepareStatement(insert);
            ps2.setString(1, username);
            ps2.setInt(2, score);
            ps2.executeUpdate();

            System.out.println("\n--- Final Score: " + score + "/5 ---");
            System.out.println("Score saved in database!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
