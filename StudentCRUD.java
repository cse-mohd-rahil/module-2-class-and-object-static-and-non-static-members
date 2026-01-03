public class StudentCRUD {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        // INSERT
        service.addStudent(new Student(1, "Mehul", 22));
        service.addStudent(new Student(2, "Amit", 21));

        System.out.println("After Insert:");
        service.displayStudents();

        // UPDATE
        service.updateStudent(2, "Amit Kumar", 22);
        System.out.println("\nAfter Update:");
        service.displayStudents();

        // DELETE
        service.deleteStudent(1);
        System.out.println("\nAfter Delete:");
        service.displayStudents();
    }
}
