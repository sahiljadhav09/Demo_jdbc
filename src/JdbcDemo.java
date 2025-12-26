import java.sql.*;
public class JdbcDemo {
    public static void main(String[] args) {
        String url ="jdbc:mysql://localhost:3306/jdbc_demo";
        String username ="root";
        String password ="Mysql@2025";

        try {
             Connection con = DriverManager.getConnection(url, "root", "Mysql@2025");
             Statement st = con.createStatement();

             ResultSet rs = st.executeQuery("SELECT * FROM student");

             while(rs.next()){
                 System.out.println(rs.getInt("id")+""+rs.getString("name"));
             }
             con.close();
        }  catch (Exception e){
            e.printStackTrace();
        }
    }
}
