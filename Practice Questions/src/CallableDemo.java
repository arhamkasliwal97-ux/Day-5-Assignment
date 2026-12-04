import java.sql.*;
public class CallableDemo {
 public static void main(String[] args) {
  try(Connection c=DBConnection.getConnection(); CallableStatement p=c.prepareCall("{CALL getStudent()}"); ResultSet r=p.executeQuery()) {
   while(r.next()) System.out.println(r.getInt("id")+" "+r.getString("name"));
  } catch(SQLException e) { System.out.println("Run database/setup.sql first if procedure is missing: "+e.getMessage()); }
 }
}
