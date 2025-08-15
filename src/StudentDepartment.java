public class StudentDepartment extends Student{
    private String department;

    public StudentDepartment(){}

    public StudentDepartment(String name, String id, String department){
        super(name, id);
        this.department=department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    public void showDetails(){
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Department: " + department);
    }
}
