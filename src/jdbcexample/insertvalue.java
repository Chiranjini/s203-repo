package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class insertvalue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sql = "INSERT INTO student (stdid, stdname) VALUES (?, ?)";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/Chiranjini", "root", "Chiru.8888");
		    PreparedStatement stmt =conn.prepareStatement(sql);
		    
		    stmt.setInt(1,  1);
		    stmt.setString(2, "Rahul");
		    
		    int rows = stmt.executeUpdate();
		    System.out.println(rows + " record inserted.");
            stmt.setInt(1, 1);           
            stmt.setString(2, "Rahul");  
            int rows1 = stmt.executeUpdate();
            System.out.println(rows1 + " record inserted.");

            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

  }

}