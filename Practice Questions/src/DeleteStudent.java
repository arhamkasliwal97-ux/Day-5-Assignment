import java.sql.*;
public class DeleteStudent {
 public static void main(String[] args) {
  String sql="DELETE FROM students WHERE id=?";
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
   p.setInt(1,4); int n=p.executeUpdate();
   System.out.println(n>0?"Record Deleted Successfully!":"Student ID not found.");
  } catch(SQLException e) { System.out.println("Delete failed: "+e.getMessage()); }
 }
}
