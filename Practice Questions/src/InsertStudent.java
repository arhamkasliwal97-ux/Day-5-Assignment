import java.sql.*;
public class InsertStudent {
 public static void main(String[] args) {
  String sql="INSERT INTO students (id,name,age,email) VALUES (?,?,?,?)";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
   p.setInt(1,4); p.setString(2,"Sneha"); p.setInt(3,20); p.setString(4,"sneha@gmail.com");
   int n=p.executeUpdate(); System.out.println(n>0?"Record Inserted Successfully!":"No record inserted.");
  } catch(SQLException e) { System.out.println("Insert failed: "+e.getMessage()); }
 }
}
