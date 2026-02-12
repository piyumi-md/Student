
package sams;




import dao.*;
import model.Student;

public class StudentDao {

    public boolean addStudent(Student s) {
        // TEMP: simulate success
        System.out.println("Student Saved:");
        System.out.println(s.getName());
        System.out.println(s.getEmail());
        System.out.println(s.getBatch());
        return true;
    }
}


