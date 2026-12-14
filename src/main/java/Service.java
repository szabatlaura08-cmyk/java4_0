import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.toString());
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if (line == null)
        break;
      if (!line.isBlank()) {
        ret.add(Student.Parse(line));
      }
    }
    reader.close();
    return ret;
  }

  public Student findStudentByName(String name) throws IOException {
    if (name == null || name.isBlank()) {
      return null;
    }
    String search = name.trim().toLowerCase();
    for (Student s : getStudents()) {
      String fullName = (s.getFirstName() + " " + s.getLastName()).trim().toLowerCase();
      if (fullName.equals(search)
          || s.getFirstName().trim().toLowerCase().equals(search)
          || s.getLastName().trim().toLowerCase().equals(search)) {
        return s;
      }
    }
    return null;
  }
}