public class StudentManager implements StudentOperations{
    String name;
    Student []students=new Student[100];
    StudentManager(){}
    StudentManager(String name){
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public boolean insertStudent(Student s) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                students[i] = s;
                return true;
            }
        }
        return false;
    }
    public boolean removeStudent(Student s) {
        for (int i = 0; i < students.length; i++) {
            if (students[i] == s) {
                students[i] = null;
                return true;
            }
        }
        return false;
    }
    public Student searchStudent(String id) {
        for (Student s : students) {
            if (s != null && s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }
    public void showAllStudents() {
        for (Student s : students) {
            if (s != null) {
                s.showDetails();
                System.out.println("--------------------");
            }
        }
    }
}
