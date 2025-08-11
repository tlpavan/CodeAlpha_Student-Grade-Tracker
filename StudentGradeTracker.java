package src.main;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentGradeTracker extends JFrame {
    private JTextField nameField, gradeField;
    private JButton addButton, showButton;
    private JTextArea resultArea;

    private ArrayList<Student> students = new ArrayList<>();

    public StudentGradeTracker() {
        setTitle("Student Grade Manager");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        nameField = new JTextField(20);
        gradeField = new JTextField(5);
        addButton = new JButton("Add Student");
        showButton = new JButton("Show Summary");
        resultArea = new JTextArea(15, 40);
        resultArea.setEditable(false);

        add(new JLabel("Student Name:"));
        add(nameField);
        add(new JLabel("Grade:"));
        add(gradeField);
        add(addButton);
        add(showButton);
        add(new JScrollPane(resultArea));

        // Action for Add Button
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        // Action for Show Button
        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showSummary();
            }
        });

        setVisible(true);
    }

    private void addStudent() {
        String name = nameField.getText();
        String gradeText = gradeField.getText();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill both fields.");
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);
            students.add(new Student(name, grade));
            resultArea.append("Added: " + name + " - " + grade + "\n");
            nameField.setText("");
            gradeField.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid grade.");
        }
    }

    private void showSummary() {
        if (students.isEmpty()) {
            resultArea.setText("No students added.");
            return;
        }

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String topStudent = "", lowStudent = "";

        for (Student s : students) {
            total += s.getGrade();
            if (s.getGrade() > highest) {
                highest = s.getGrade();
                topStudent = s.getName();
            }
            if (s.getGrade() < lowest) {
                lowest = s.getGrade();
                lowStudent = s.getName();
            }
        }

        double average = total / students.size();

        resultArea.append("\n--- Summary Report ---\n");
        for (Student s : students) {
            resultArea.append(s.getName() + ": " + s.getGrade() + "\n");
        }
        resultArea.append("Average: " + average + "\n");
        resultArea.append("Highest: " + highest + " (by " + topStudent + ")\n");
        resultArea.append("Lowest: " + lowest + " (by " + lowStudent + ")\n");
    }

    public static void main(String[] args) {
        new StudentGradeTracker();
    }
}