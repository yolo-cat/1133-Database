// 匯入SQL庫
import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDate;

public class Main {

  // 邏輯測試
  //  定義一個main方法
  public static void main(String[] args) {
    //    // 創建一個Student對象
    //    Student student = new Student(1, "John", "Doe", "john.doe@example.com", LocalDate.of(2000,
    // 1, 1));
    //
    //    // 輸出學生信息
    //    System.out.println("學生姓名: " + student.getFirstName() + student.getLastName());
    //    System.out.println("學生出生日期: " + student.getBirthDate());
    //  }

    // 實例化學生數據庫管理器
    StudentDatabaseManger dbManager = new StudentDatabaseManger();

    ////    創建新表單，表單名稱為 Student
    //    dbManager.createStudentTable();

    // 添加學生到數據庫
    dbManager.addStudent(1, "John", "Doe", "john.doe@gmail.com", "2000-01-01");
  }
}
