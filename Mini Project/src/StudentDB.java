import java.sql.*;
import java.util.Scanner;

public class StudentDB {
 private static final Scanner in=new Scanner(System.in);
 public static void main(String[] args) {
  System.out.println("====================================\n   STUDENT MANAGEMENT SYSTEM\n          JDBC + MySQL\n====================================");
  while(true) {
   System.out.println("\n1 Add New Student\n2 View All Students\n3 Search Student by ID or Name\n4 Update Student Details\n5 Delete Student\n6 Display Table Metadata\n0 Exit");
   int ch=readInt("Enter choice: ");
   switch(ch) {
    case 1 -> add(); case 2 -> view(); case 3 -> search(); case 4 -> update(); case 5 -> delete(); case 6 -> metadata();
    case 0 -> { System.out.println("Goodbye!"); return; }
    default -> System.out.println("Choose a number from 0 to 6.");
   }
  }
 }
 private static void add() {
  String name=nonempty("Name: "), email=nonempty("Email: ");
  if(!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) { System.out.println("Invalid email."); return; }
  int age=readInt("Age (>0): "); if(age<=0){System.out.println("Age must be positive.");return;}
  String course=nonempty("Course: "); double marks=readDouble("Marks (0-100): ");
  if(marks<0||marks>100){System.out.println("Marks must be 0-100.");return;}
  String q="INSERT INTO students(name,email,age,course,marks) VALUES(?,?,?,?,?)";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q,Statement.RETURN_GENERATED_KEYS)){
   p.setString(1,name);p.setString(2,email);p.setInt(3,age);p.setString(4,course);p.setDouble(5,marks);p.executeUpdate();
   try(ResultSet k=p.getGeneratedKeys()){if(k.next())System.out.println("Added. Student ID: "+k.getInt(1));}
  }catch(SQLException e){System.out.println("Add failed: "+e.getMessage());}
 }
 private static void view() {
  String q="SELECT * FROM students";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q);ResultSet r=p.executeQuery()){print(r);}
  catch(SQLException e){System.out.println("View failed: "+e.getMessage());}
 }
 private static void search() {
  System.out.println("1 Search by ID\n2 Search by Name"); int ch=readInt("Choose: ");
  String q=ch==1?"SELECT * FROM students WHERE id=?":ch==2?"SELECT * FROM students WHERE name LIKE ?":null;
  if(q==null){System.out.println("Invalid option.");return;}
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
   if(ch==1)p.setInt(1,readInt("ID: "));else p.setString(1,"%"+nonempty("Name/part of name: ")+"%");
   try(ResultSet r=p.executeQuery()){print(r);}
  }catch(SQLException e){System.out.println("Search failed: "+e.getMessage());}
 }
 private static void update() {
  int id=readInt("Student ID: "); String course=nonempty("New course: "); double marks=readDouble("New marks (0-100): ");
  if(marks<0||marks>100){System.out.println("Marks must be 0-100.");return;}
  String q="UPDATE students SET course=?,marks=? WHERE id=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
   p.setString(1,course);p.setDouble(2,marks);p.setInt(3,id);
   System.out.println(p.executeUpdate()>0?"Updated successfully.":"Student ID not found.");
  }catch(SQLException e){System.out.println("Update failed: "+e.getMessage());}
 }
 private static void delete() {
  int id=readInt("Student ID to delete: "); String q="DELETE FROM students WHERE id=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
   p.setInt(1,id);System.out.println(p.executeUpdate()>0?"Deleted successfully.":"Student ID not found.");
  }catch(SQLException e){System.out.println("Delete failed: "+e.getMessage());}
 }
 private static void metadata() {
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM students");ResultSet r=p.executeQuery()){
   ResultSetMetaData m=r.getMetaData();System.out.println("\nTABLE METADATA");
   for(int i=1;i<=m.getColumnCount();i++)System.out.printf("%-18s %s%n",m.getColumnName(i),m.getColumnTypeName(i));
  }catch(SQLException e){System.out.println("Metadata failed: "+e.getMessage());}
 }
 private static void print(ResultSet r)throws SQLException {
  ResultSetMetaData m=r.getMetaData();int n=m.getColumnCount();
  for(int i=1;i<=n;i++)System.out.printf("%-17s",m.getColumnName(i));System.out.println();
  boolean found=false;while(r.next()){found=true;for(int i=1;i<=n;i++)System.out.printf("%-17s",String.valueOf(r.getObject(i)));System.out.println();}
  if(!found)System.out.println("No records found.");
 }
 private static int readInt(String s){while(true){try{System.out.print(s);return Integer.parseInt(in.nextLine().trim());}catch(NumberFormatException e){System.out.println("Enter a valid whole number.");}}}
 private static double readDouble(String s){while(true){try{System.out.print(s);return Double.parseDouble(in.nextLine().trim());}catch(NumberFormatException e){System.out.println("Enter a valid number.");}}}
 private static String nonempty(String s){while(true){System.out.print(s);String v=in.nextLine().trim();if(!v.isEmpty())return v;System.out.println("Cannot be empty.");}}
}
