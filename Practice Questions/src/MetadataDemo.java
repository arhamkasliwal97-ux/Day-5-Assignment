import java.sql.*;
public class MetadataDemo {
 public static void main(String[] args) {
  try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM students"); ResultSet r=p.executeQuery()) {
   ResultSetMetaData m=r.getMetaData();
   for(int i=1;i<=m.getColumnCount();i++) System.out.println(m.getColumnName(i)+" - "+m.getColumnTypeName(i));
  } catch(SQLException e) { System.out.println("Metadata failed: "+e.getMessage()); }
 }
}
