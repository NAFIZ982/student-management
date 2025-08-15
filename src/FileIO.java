import java.io.*;
import java.util.Scanner;

public class FileIO {
    private static final String FILE_PATH = "./File/data/students.txt";

    public static void saveStudentToFile(Student s) {
        try {
            File dir = new File("./File/data");
            if (!dir.exists()) dir.mkdirs();

            FileWriter writer = new FileWriter(FILE_PATH, true);
            String line = "";

            if (s instanceof StudentCGPA) {
                StudentCGPA sc = (StudentCGPA) s;
                line = "CGPA;" + sc.getName() + ";" + sc.getId() + ";" + sc.getCgpa() + "\n";
            } else if (s instanceof StudentDepartment) {
                StudentDepartment sd = (StudentDepartment) s;
                line = "DEPT;" + sd.getName() + ";" + sd.getId() + ";" + sd.getDepartment() + "\n";
            }

            writer.write(line);
            writer.close();
        } catch (IOException e) {
            System.out.println("Cannot write to file: " + e.getMessage());
        }
    }

    public static void loadStudentsFromFile(StudentManager manager) {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
                return;
            }

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(";");
                if (data.length < 4) continue;

                String type = data[0];
                String name = data[1];
                String id = data[2];

                if (type.equals("CGPA")) {
                    double cgpa = Double.parseDouble(data[3]);
                    StudentCGPA student = new StudentCGPA(name, id, cgpa);
                    manager.insertStudent(student);
                } else if (type.equals("DEPT")) {
                    String dept = data[3];
                    StudentDepartment student = new StudentDepartment(name, id, dept);
                    manager.insertStudent(student);
                }
            }

            scanner.close();
        } catch (IOException e) {
            System.out.println("Cannot read file: " + e.getMessage());
        }
    }
}
