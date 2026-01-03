import java.util.ArrayList;

class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    // CREATE / INSERT
    void addStudent(Student s) {
        students.add(s);
    }

    // READ
    void displayStudents() {
        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.age);
        }
    }

    
    void updateStudent(int id, String newName, int newAge) {
        for (Student s : students) {
            if (s.id == id) {
                s.name = newName;
                s.age = newAge;
            }
        }
    }
    
    void deleteStudent(int id) {
        Student removeStudent = null;
        for (Student s : students) {
            if (s.id == id) {
                removeStudent = s;
            }
        }
        students.remove(removeStudent);
    }
}