public class StudentCGPA extends Student{
    private double cgpa;

    public StudentCGPA(){}

    public StudentCGPA(String name,String id,double cgpa){
        super(name,id);
        this.cgpa=cgpa;
    }
    public void setCgpa(double cgpa) {
        if (cgpa >= 0.0 && cgpa <= 4.0) {
            this.cgpa = cgpa;
        }
    }

    public double getCgpa() {
        return cgpa;
    }
    public void showDetails(){
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("CGPA: " + cgpa);
    }
}
