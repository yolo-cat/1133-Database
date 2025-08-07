import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDatabaseManger {

  private static final String URL = "jdbc:mariadb://140.134.24.157:23306/D1397056_0807";
  private static final String USER = "root";
  private static final String PASSWORD = "pbiecs123456";

  private Connection connect() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASSWORD);
  }

  //  實體化學生數據庫管理器
  public StudentDatabaseManger() {
    // 初始化數據庫連接或其他設置
    try {
      Class.forName("org.mariadb.jdbc.Driver");
      System.out.println("Database connection initialized.");
    } catch (ClassNotFoundException e) {
      e.printStackTrace();
      System.out.println("Database connection failed.");
    }
  }

  //  創建學生資料表單
  public void createStudentTable() {
    String sql =
        "CREATE TABLE IF NOT EXISTS Student ("
            + "student_id INT AUTO_INCREMENT PRIMARY KEY, "
            + "first_name VARCHAR(50) NOT NULL, "
            + "last_name VARCHAR(50) NOT NULL, "
            + "email VARCHAR(100) NOT NULL UNIQUE, "
            + "date_of_birth DATE NOT NULL"
            + ")";
    try (Connection conn = connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.executeUpdate();
      System.out.println("Student table created successfully.");
    } catch (SQLException e) {
      e.printStackTrace();
      System.out.println("Failed to create student table.");
    }
  }

  // 添加學生到數據庫
  public void addStudent(
      int studentId, String firstName, String lastName, String email, String dateOfBirth) {
    // 實現添加學生的邏輯

    String sql =
        "INSERT INTO Student (first_name, last_name, email, date_of_birth) VALUES (?, ?, ?, ?)";
    try (Connection conn = connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, "John");
      pstmt.setString(2, "Doe");
      pstmt.setString(3, "john.doe@example.com");
      pstmt.setString(4, "2000-01-01");
      pstmt.executeUpdate();
    } catch (SQLException e) {
      e.printStackTrace();
    }

    System.out.println("Adding student: " + studentId);
  }

  // 刪除學生從數據庫
  public void deleteStudent(int studentId) {
    // 實現刪除學生的邏輯
    System.out.println("Deleting student with ID: " + studentId);
  }

  // 更新學生信息
  public void updateStudent(Student student) {
    // 實現更新學生信息的邏輯

    //    String sql = "UPDATE Student SET first_name = ?, last_name = ?, email = ?, date_of_birth =
    // ? WHERE student_id = ?";
    //    try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
    //      pstmt.setString(1, "Jane");
    //      pstmt.setString(2, "Doe");
    //      pstmt.setString(3, "jane.doe@example.com");
    //      pstmt.setString(4, "2000-02-02");
    //      pstmt.setInt(5, 1);
    //      pstmt.executeUpdate();
    //    }

    System.out.println("Updating student: " + student);
  }

  // 查詢學生信息
  public Student getStudent(int studentId) {
    // 實現查詢學生信息的邏輯
    System.out.println("Getting student with ID: " + studentId);
    return null; // 返回查詢到的學生對象
  }
}
