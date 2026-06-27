import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTracker extends JFrame {

    static class Student {
        String name;
        double marks;
        String grade;

        Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
            this.grade = calculateGrade(marks);
        }

        static String calculateGrade(double marks) {
            if (marks >= 90) return "A+";
            else if (marks >= 80) return "A";
            else if (marks >= 70) return "B";
            else if (marks >= 60) return "C";
            else if (marks >= 50) return "D";
            else return "F";
        }
    }

    private final ArrayList<Student> students = new ArrayList<>();

    private JTextField nameField;
    private JTextField marksField;

    private JLabel averageLabel;
    private JLabel highestLabel;
    private JLabel lowestLabel;
    private JLabel totalLabel;

    private JProgressBar averageBar;

    private DefaultTableModel tableModel;

    public StudentGradeTracker() {

        setTitle("Smart Student Grade Tracker");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Color bg = new Color(245, 247, 250);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(bg);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Header
        JLabel heading = new JLabel(
                "SMART STUDENT GRADE TRACKER",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        inputPanel.setBorder(
                BorderFactory.createTitledBorder("Add Student"));

        nameField = new JTextField();
        marksField = new JTextField();

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Generate Report");

        inputPanel.add(new JLabel("Student Name"));
        inputPanel.add(new JLabel("Marks"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(nameField);
        inputPanel.add(marksField);
        inputPanel.add(addButton);

        // Table
        String[] columns = {"Name", "Marks", "Grade"};

        tableModel = new DefaultTableModel(columns, 0);

        JTable table = new JTable(tableModel);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Stats Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(6, 1, 10, 10));
        statsPanel.setBorder(
                BorderFactory.createTitledBorder("Statistics"));

        totalLabel = new JLabel("Total Students : 0");
        averageLabel = new JLabel("Average : 0");
        highestLabel = new JLabel("Highest : 0");
        lowestLabel = new JLabel("Lowest : 0");

        averageBar = new JProgressBar(0, 100);
        averageBar.setStringPainted(true);

        statsPanel.add(totalLabel);
        statsPanel.add(averageLabel);
        statsPanel.add(highestLabel);
        statsPanel.add(lowestLabel);
        statsPanel.add(averageBar);
        statsPanel.add(reportButton);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(statsPanel, BorderLayout.EAST);

        add(mainPanel);

        addButton.addActionListener(e -> addStudent());

        reportButton.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        generateReport(),
                        "Student Report",
                        JOptionPane.INFORMATION_MESSAGE
                ));
    }

    private void addStudent() {

        try {

            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter student name");
                return;
            }

            double marks =
                    Double.parseDouble(marksField.getText());

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(
                        this,
                        "Marks must be between 0 and 100");
                return;
            }

            Student student =
                    new Student(name, marks);

            students.add(student);

            tableModel.addRow(new Object[]{
                    student.name,
                    student.marks,
                    student.grade
            });

            updateStatistics();

            nameField.setText("");
            marksField.setText("");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter valid marks");
        }
    }

    private void updateStatistics() {

        if (students.isEmpty())
            return;

        double total = 0;
        double highest = students.get(0).marks;
        double lowest = students.get(0).marks;

        for (Student s : students) {

            total += s.marks;

            if (s.marks > highest)
                highest = s.marks;

            if (s.marks < lowest)
                lowest = s.marks;
        }

        double average = total / students.size();

        totalLabel.setText(
                "Total Students : " + students.size());

        averageLabel.setText(
                String.format("Average : %.2f", average));

        highestLabel.setText(
                String.format("Highest : %.2f", highest));

        lowestLabel.setText(
                String.format("Lowest : %.2f", lowest));

        averageBar.setValue((int) average);
        averageBar.setString(
                String.format("%.2f%%", average));
    }

    private String generateReport() {

        StringBuilder report = new StringBuilder();

        report.append("===== STUDENT REPORT =====\n\n");

        for (Student s : students) {

            report.append("Name : ")
                  .append(s.name)
                  .append(" | Marks : ")
                  .append(s.marks)
                  .append(" | Grade : ")
                  .append(s.grade)
                  .append("\n");
        }

        report.append("\n");
        report.append(totalLabel.getText()).append("\n");
        report.append(averageLabel.getText()).append("\n");
        report.append(highestLabel.getText()).append("\n");
        report.append(lowestLabel.getText()).append("\n");

        return report.toString();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new StudentGradeTracker().setVisible(true));
    }
}