import java.time.LocalDate;

public class Student {

  // 定義一組 private 學生數據結構
  private int studentId;
  private String firstName;
  private String lastName;
  private String email;
  //  localdate birthdate
  private LocalDate birthDate;

  //  實體化學生
  public Student(
      int studentId, String firstName, String lastName, String email, LocalDate birthDate) {
    this.studentId = studentId;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.birthDate = birthDate;
  }

  //  getter方法
  public int getStudentId() {
    return studentId;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getEmail() {
    return email;
  }

  public LocalDate getBirthDate() {
    return birthDate;
  }

  //  setter方法
  public void setStudentId(int studentId) {
    this.studentId = studentId;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setBirthDate(LocalDate birthDate) {
    this.birthDate = birthDate;
  }

  @Override
  public String toString() {
    return "Student{"
        + "studentId="
        + studentId
        + ", firstName='"
        + firstName
        + '\''
        + ", lastName='"
        + lastName
        + '\''
        + ", email='"
        + email
        + '\''
        + ", birthDate="
        + birthDate
        + '}';
  }
}
