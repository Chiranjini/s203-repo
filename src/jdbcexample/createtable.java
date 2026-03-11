package jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class createtable {

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/pavan",
                "root",
                "Chiru.8888");
        Statement st = conn.createStatement();
        String query =
            "CREATE TABLE IF NOT EXISTS student (" +
            "stdid INT, stdname VARCHAR(50))";
        boolean result = st.execute(query);
        System.out.println(result); // ✅ will print false
    }
}
