import java.sql.*;
public class DisplayStudent {
 public static void main(String[] args) {
  String sql="SELECT id,name,age,email,course,marks FROM students";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql); ResultSet r=p.executeQuery()) {
   System.out.printf("%-5s %-18s %-5s %-26s %-20s %-8s%n","ID","NAME","AGE","EMAIL","COURSE","MARKS");
   while(r.next()) System.out.printf("%-5d %-18s %-5d %-26s %-20s %-8s%n",
    r.getInt("id"),r.getString("name"),r.getInt("age"),r.getString("email"),r.getString("course"),r.getObject("marks"));
  } catch(SQLException e) { System.out.println("Display failed: "+e.getMessage()); }
 }
}
