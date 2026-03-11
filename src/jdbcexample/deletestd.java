package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class deletestd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		String sql = "delete from student where stdid=?";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/pavan", "root", "Chiru.8888");
		    PreparedStatement stmt =conn.prepareStatement(sql);
		    
		    stmt.setInt(1, 1);
		    
		    int rows = stmt.executeUpdate();
         System.out.println(rows + " record inserted. ");
		    
		    stmt.close();
		    conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
