package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class updateexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sql = "update student SET stdname=? where stdid=?";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/pavan", "root", "Chiru.8888");
		    PreparedStatement stmt =conn.prepareStatement(sql);
		    
		    stmt.setInt(2, 1);
		    stmt.setString(1,  "gopi");
		    
		    int rows = stmt.executeUpdate();
		    System.out.println(rows + " record inserted. ");
		    
		    stmt.close();
		    conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
