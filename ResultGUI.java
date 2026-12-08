import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class Student {
    String name;
    int[] marks;
    int total;
    double percentage;
    double cgpa;
    String grade;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
        total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        percentage = total / 5.0;
        cgpa = percentage / 9.5;
        if (percentage >= 75) {
            grade = "A";
        } else if (percentage >= 60) {
            grade = "B";
        } else if (percentage >= 50) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }
    }

    String report(int rank) {
        String text = "Rank: " + rank + "\n";
        text = text + "Name: " + name + "\n";
        for (int i = 0; i < marks.length; i++) {
            text = text + "Subject " + (i + 1) + ": " + marks[i] + "\n";
        }
        text = text + "Total: " + total + "\n";
        text = text + "Percentage: " + String.format("%.2f", percentage) + "\n";
        text = text + "CGPA: " + String.format("%.2f", cgpa) + "\n";
        text = text + "Grade: " + grade + "\n";
        text = text + "-----------------------------\n";
        return text;
    }
}

public class ResultGUI extends Frame implements ActionListener {
    TextField nameField;
    TextField[] markFields = new TextField[5];
    Button addButton, rankButton, saveButton;
    TextArea area;
    ArrayList<Student> students = new ArrayList<Student>();

    ResultGUI() {
        setLayout(new FlowLayout());
        setTitle("Student Result Processing");

        add(new Label("Name:"));
        nameField = new TextField(20);
        add(nameField);

        for (int i = 0; i < 5; i++) {
            add(new Label("Subject " + (i + 1) + ":"));
            markFields[i] = new TextField(5);
            add(markFields[i]);
        }

        addButton = new Button("Add Student");
        rankButton = new Button("Show Ranks");
        saveButton = new Button("Save Report Cards");
        add(addButton);
        add(rankButton);
        add(saveButton);

        area = new TextArea(18, 55);
        add(area);

        addButton.addActionListener(this);
        rankButton.addActionListener(this);
        saveButton.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setSize(480, 560);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            addStudent();
        } else if (e.getSource() == rankButton) {
            showRanks();
        } else if (e.getSource() == saveButton) {
            saveReports();
        }
    }

    void addStudent() {
        String name = nameField.getText().trim();
        if (name.equals("")) {
            area.append("Please enter student name\n");
            return;
        }
        int[] marks = new int[5];
        try {
            for (int i = 0; i < 5; i++) {
                marks[i] = Integer.parseInt(markFields[i].getText().trim());
                if (marks[i] < 0 || marks[i] > 100) {
                    area.append("Marks must be between 0 and 100\n");
                    return;
                }
            }
        } catch (NumberFormatException ex) {
            area.append("Please enter valid marks\n");
            return;
        }
        students.add(new Student(name, marks));
        area.append("Student added: " + name + "\n");
        nameField.setText("");
        for (int i = 0; i < 5; i++) {
            markFields[i].setText("");
        }
    }

    ArrayList<Student> sortedList() {
        ArrayList<Student> sorted = new ArrayList<Student>(students);
        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - 1 - i; j++) {
                if (sorted.get(j).total < sorted.get(j + 1).total) {
                    Student temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }
        return sorted;
    }

    void showRanks() {
        if (students.isEmpty()) {
            area.setText("No students added\n");
            return;
        }
        ArrayList<Student> sorted = sortedList();
        area.setText("");
        for (int i = 0; i < sorted.size(); i++) {
            area.append(sorted.get(i).report(i + 1));
        }
    }

    void saveReports() {
        if (students.isEmpty()) {
            area.append("No students to save\n");
            return;
        }
        try {
            FileWriter fw = new FileWriter("reportcards.txt");
            ArrayList<Student> sorted = sortedList();
            for (int i = 0; i < sorted.size(); i++) {
                fw.write(sorted.get(i).report(i + 1));
            }
            fw.close();
            area.append("Report cards saved in reportcards.txt\n");
        } catch (IOException ex) {
            area.append("Error saving file\n");
        }
    }

    public static void main(String[] args) {
        new ResultGUI();
    }
}
