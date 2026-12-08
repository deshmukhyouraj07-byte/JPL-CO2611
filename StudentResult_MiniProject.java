import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) {
        super(msg);
    }
}

class Student {
    String name;
    String rollNo;
    int[] marks;
    int total;
    double percentage;
    double cgpa;
    String grade;
    String status;
    int rank;

    Student(String name, String rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
        calculate();
    }

    void calculate() {
        total = 0;
        boolean failed = false;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
            if (marks[i] < 40) {
                failed = true;
            }
        }

        percentage = (double) total / marks.length;
        cgpa = percentage / 9.5;

        if (failed) {
            grade = "F";
            status = "FAIL";
        } else {
            status = "PASS";
            if (percentage >= 90)
                grade = "O";
            else if (percentage >= 80)
                grade = "A+";
            else if (percentage >= 70)
                grade = "A";
            else if (percentage >= 60)
                grade = "B";
            else if (percentage >= 50)
                grade = "C";
            else
                grade = "D";
        }
    }

    String getReportCard(String[] subjects) {
        String s = "";
        s = s + "----------------------------------------\n";
        s = s + "           STUDENT REPORT CARD\n";
        s = s + "----------------------------------------\n";
        s = s + "Name       : " + name + "\n";
        s = s + "Roll No    : " + rollNo + "\n";
        for (int i = 0; i < subjects.length; i++) {
            s = s + subjects[i] + " : " + marks[i] + "\n";
        }
        s = s + "Total      : " + total + " / " + (marks.length * 100) + "\n";
        s = s + "Percentage : " + String.format("%.2f", percentage) + " %\n";
        s = s + "CGPA       : " + String.format("%.2f", cgpa) + "\n";
        s = s + "Grade      : " + grade + "\n";
        s = s + "Result     : " + status + "\n";
        s = s + "Rank       : " + rank + "\n";
        s = s + "----------------------------------------\n\n";
        return s;
    }
}

public class StudentResult_Mini Project extends JFrame implements ActionListener {

    String[] subjects = {"Maths   ", "Physics ", "Chemistry", "English ", "Java    "};

    JTextField nameField, rollField;
    JTextField[] markFields = new JTextField[5];
    JButton addBtn, resultBtn, saveBtn, clearBtn;
    JTextArea outputArea;

    ArrayList<Student> list = new ArrayList<Student>();

    StudentResult() {
        setTitle("Student Result Processing");
        setSize(600, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        nameField = new JTextField();
        rollField = new JTextField();

        inputPanel.add(new JLabel("Student Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Roll No:"));
        inputPanel.add(rollField);

        for (int i = 0; i < 5; i++) {
            markFields[i] = new JTextField();
            inputPanel.add(new JLabel(subjects[i].trim() + " (out of 100):"));
            inputPanel.add(markFields[i]);
        }

        JPanel btnPanel = new JPanel(new FlowLayout());
        addBtn = new JButton("Add Student");
        resultBtn = new JButton("Show Results");
        saveBtn = new JButton("Save Report Cards");
        clearBtn = new JButton("Clear Fields");

        addBtn.addActionListener(this);
        resultBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        btnPanel.add(addBtn);
        btnPanel.add(resultBtn);
        btnPanel.add(saveBtn);
        btnPanel.add(clearBtn);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(btnPanel, BorderLayout.SOUTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(outputArea);

        add(topPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            addStudent();
        } else if (e.getSource() == resultBtn) {
            showResults();
        } else if (e.getSource() == saveBtn) {
            saveToFile();
        } else if (e.getSource() == clearBtn) {
            clearFields();
        }
    }

    void addStudent() {
        try {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();

            if (name.equals("") || roll.equals("")) {
                throw new InvalidMarksException("Name and Roll No cannot be empty!");
            }

            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).rollNo.equals(roll)) {
                    throw new InvalidMarksException("Roll No " + roll + " already exists!");
                }
            }

            int[] marks = new int[5];
            for (int i = 0; i < 5; i++) {
                marks[i] = Integer.parseInt(markFields[i].getText().trim());
                if (marks[i] < 0 || marks[i] > 100) {
                    throw new InvalidMarksException("Marks must be between 0 and 100!");
                }
            }

            Student s = new Student(name, roll, marks);
            list.add(s);
            calculateRanks();

            JOptionPane.showMessageDialog(this, "Student added successfully!");
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers in all marks fields!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidMarksException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void calculateRanks() {
        Collections.sort(list, new Comparator<Student>() {
            public int compare(Student a, Student b) {
                return b.total - a.total;
            }
        });

        for (int i = 0; i < list.size(); i++) {
            if (i > 0 && list.get(i).total == list.get(i - 1).total) {
                list.get(i).rank = list.get(i - 1).rank;
            } else {
                list.get(i).rank = i + 1;
            }
        }
    }

    void showResults() {
        if (list.size() == 0) {
            JOptionPane.showMessageDialog(this, "No students added yet!");
            return;
        }

        outputArea.setText("");
        for (int i = 0; i < list.size(); i++) {
            outputArea.append(list.get(i).getReportCard(subjects));
        }
    }

    void saveToFile() {
        if (list.size() == 0) {
            JOptionPane.showMessageDialog(this, "No data to save!");
            return;
        }

        try {
            FileWriter fw = new FileWriter("ReportCards.txt");
            PrintWriter pw = new PrintWriter(fw);

            pw.println("======== CLASS RESULT ========\n");
            for (int i = 0; i < list.size(); i++) {
                pw.print(list.get(i).getReportCard(subjects));
            }

            pw.close();
            JOptionPane.showMessageDialog(this, "Report cards saved in ReportCards.txt");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error while saving file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void clearFields() {
        nameField.setText("");
        rollField.setText("");
        for (int i = 0; i < 5; i++) {
            markFields[i].setText("");
        }
    }

    public static void main(String[] args) {
        new StudentResult();
    }
}
