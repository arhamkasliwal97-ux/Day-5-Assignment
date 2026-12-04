import java.sql.*;
public class UpdateStudent {
 public static void main(String[] args) {
  String sql="UPDATE students SET age=? WHERE id=?";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
   p.setInt(1,23); p.setInt(2,1); int n=p.executeUpdate();
   System.out.println(n>0?"Record Updated Successfully!":"Student ID not found.");
  } catch(SQLException e) { System.out.println("Update failed: "+e.getMessage()); }
 }
}
