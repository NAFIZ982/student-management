import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentGUI extends JFrame implements ActionListener {
    private JLabel nameLabel, idLabel, deptLabel, cgpaLabel;
    private JTextField nameField, idField, deptField, cgpaField;
    private JButton addCGPABtn, addDeptBtn, searchBtn, showAllBtn, exitBtn;
    private JTextArea displayArea;

    StudentManager manager;

    public StudentGUI() {
        super("Student Management System");

        manager = new StudentManager("Admin");
        FileIO.loadStudentsFromFile(manager);

        setLayout(null);
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        nameLabel = new JLabel("Name:");
        idLabel = new JLabel("ID:");
        deptLabel = new JLabel("Department:");
        cgpaLabel = new JLabel("CGPA:");

        nameField = new JTextField();
        idField = new JTextField();
        deptField = new JTextField();
        cgpaField = new JTextField();

        addCGPABtn = new JButton("Add CGPA Student");
        addDeptBtn = new JButton("Add Dept Student");
        searchBtn = new JButton("Search by ID");
        showAllBtn = new JButton("Show All Students");
        exitBtn = new JButton("Exit");

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Positioning
        nameLabel.setBounds(30, 30, 100, 25);
        idLabel.setBounds(30, 70, 100, 25);
        deptLabel.setBounds(30, 110, 100, 25);
        cgpaLabel.setBounds(30, 150, 100, 25);

        nameField.setBounds(150, 30, 150, 25);
        idField.setBounds(150, 70, 150, 25);
        deptField.setBounds(150, 110, 150, 25);
        cgpaField.setBounds(150, 150, 150, 25);

        addCGPABtn.setBounds(320, 30, 180, 30);
        addDeptBtn.setBounds(320, 70, 180, 30);
        searchBtn.setBounds(320, 110, 180, 30);
        showAllBtn.setBounds(320, 150, 180, 30);
        exitBtn.setBounds(320, 190, 180, 30);

        scrollPane.setBounds(30, 240, 630, 200);

        // Adding components
        add(nameLabel); add(nameField);
        add(idLabel); add(idField);
        add(deptLabel); add(deptField);
        add(cgpaLabel); add(cgpaField);

        add(addCGPABtn); add(addDeptBtn);
        add(searchBtn); add(showAllBtn); add(exitBtn);
        add(scrollPane);

        // Listeners
        addCGPABtn.addActionListener(this);
        addDeptBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        showAllBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addCGPABtn) {
            String name = nameField.getText();
            String id = idField.getText();
            double cgpa;

            try {
                cgpa = Double.parseDouble(cgpaField.getText());
                if (cgpa < 0.0 || cgpa > 4.0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid CGPA (0.0 - 4.0)", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            StudentCGPA student = new StudentCGPA(name, id, cgpa);
            if (manager.insertStudent(student)) {
                FileIO.saveStudentToFile(student);
                JOptionPane.showMessageDialog(this, "CGPA Student Added");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Cannot add more students.");
            }

        } else if (e.getSource() == addDeptBtn) {
            String name = nameField.getText();
            String id = idField.getText();
            String dept = deptField.getText();

            StudentDepartment student = new StudentDepartment(name, id, dept);
            if (manager.insertStudent(student)) {
                FileIO.saveStudentToFile(student);
                JOptionPane.showMessageDialog(this, "Department Student Added");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Cannot add more students.");
            }

        } else if (e.getSource() == searchBtn) {
            String id = idField.getText();
            Student s = manager.searchStudent(id);
            if (s != null) {
                displayArea.setText(getStudentDetails(s));
            } else {
                displayArea.setText("Student not found.");
            }

        } else if (e.getSource() == showAllBtn) {
            displayArea.setText("");
            for (Student s : manager.students) {
                if (s != null) {
                    displayArea.append(getStudentDetails(s));
                    displayArea.append("----------------------------\n");
                }
            }

        } else if (e.getSource() == exitBtn) {
            
           
            System.exit(0);
        }
    }

    private String getStudentDetails(Student s) {
        if (s instanceof StudentCGPA) {
            StudentCGPA sc = (StudentCGPA) s;
            return "Name: " + sc.getName() + "\nID: " + sc.getId() + "\nCGPA: " + sc.getCgpa() + "\n";
        } else if (s instanceof StudentDepartment) {
            StudentDepartment sd = (StudentDepartment) s;
            return "Name: " + sd.getName() + "\nID: " + sd.getId() + "\nDepartment: " + sd.getDepartment() + "\n";
        }
        return "";
    }

    private void clearFields() {
        nameField.setText("");
        idField.setText("");
        deptField.setText("");
        cgpaField.setText("");
    }
}
