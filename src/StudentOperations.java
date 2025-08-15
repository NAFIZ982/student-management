public interface StudentOperations {
    boolean insertStudent(Student s);
    boolean removeStudent(Student s);
    Student searchStudent(String id);
    void showAllStudents();
}
