 package Student_result_management;
 import java.sql.*;
  import java.util.Scanner;

  public class App {
      private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
      private static final String USER = "root";
      private static final String PASS = "debjoy@123";

      public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
          try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
              System.out.println("Connected to database! Let's manage students.");

              while (true) {
                  System.out.println("\nChoose: 1.Add Student 2.View All 3.Update 4.Delete 5.Exit");
                  int choice = scanner.nextInt();
                  scanner.nextLine();

                  if (choice == 1) {
                      // Create: Add a student
                      System.out.print("ID: ");
                      int id = scanner.nextInt();
                      scanner.nextLine();
                      System.out.print("Name: ");
                      String name = scanner.nextLine();
                      System.out.print("Course: ");
                      String course = scanner.nextLine();
                      addStudent(conn, id, name, course);
                  } else if (choice == 2) {
                      // Read: View all students
                      viewStudents(conn);
                  } // Add similar for update/delete...
                  else if (choice == 5) break;
              }
          } catch (SQLException e) {
              e.printStackTrace();
          }
      }

      // Example method for adding a student (Create)
      private static void addStudent(Connection conn, int id, String name, String course) throws SQLException {
          String sql = "INSERT INTO students (studentId, name, course) VALUES (?, ?, ?)";
          PreparedStatement stmt = conn.prepareStatement(sql);
          stmt.setInt(1, id);
          stmt.setString(2, name);
          stmt.setString(3, course);
          stmt.executeUpdate();
          System.out.println("Student added!");
      }

      // Example method for viewing students (Read)
      private static void viewStudents(Connection conn) throws SQLException {
          String sql = "SELECT * FROM students";
          Statement stmt = conn.createStatement();
          ResultSet rs = stmt.executeQuery(sql);
          while (rs.next()) {
              System.out.println("ID: " + rs.getInt("studentId") + ", Name: " + rs.getString("name") + ", Course: " + rs.getString("course"));
          }
      }
      // Add update/delete methods similarly...
  }
  