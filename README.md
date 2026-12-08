# Student Result Processing System

A desktop GUI application in Java (Swing) that takes student marks, calculates the result, and generates report cards. It was built as the mini project for the **Java Programming Lab (COVS303)**.

## Features

- Enter student name, roll number and marks for 5 subjects through a form
- Calculates **total, percentage, CGPA, grade and pass/fail status** automatically
- Assigns a **rank** among all students based on total marks (equal totals share the same rank)
- Displays the report cards of all students on screen
- **Saves all report cards to a text file** (`ReportCards.txt`)
- Input validation with a custom exception and clear error pop-ups

## Technologies Used

| Item | Details |
|------|---------|
| Language | Java |
| GUI | Swing (`javax.swing`) and AWT (`java.awt`) |
| File handling | `java.io` (`FileWriter`, `PrintWriter`) |
| Collections | `ArrayList`, `Collections.sort` with `Comparator` (`java.util`) |
| Concepts | Classes and objects, custom exception, event handling, file I/O |

## Subjects

Maths, Physics, Chemistry, English and Java, each out of 100.

## How It Works

1. Enter the **name**, **roll number** and **marks** of a student, then click **Add Student**.
2. Repeat for every student in the class.
3. Click **Show Results** to see every report card, ranked by total marks.
4. Click **Save Report Cards** to write them to `ReportCards.txt` in the project folder.
5. Click **Clear Fields** to empty the form.

## Calculation Rules

- **Total** = sum of marks in all 5 subjects (out of 500)
- **Percentage** = total / 5
- **CGPA** = percentage / 9.5
- A student **fails** if marks in **any one subject are below 40**, and the grade is then `F`

| Percentage | Grade |
|------------|-------|
| 90 and above | O |
| 80 to 89.99 | A+ |
| 70 to 79.99 | A |
| 60 to 69.99 | B |
| 50 to 59.99 | C |
| Below 50 | D |

## Validation

The program shows an error message if:

- Name or roll number is empty
- The roll number already exists
- Any marks field is not a number
- Marks are less than 0 or more than 100

Invalid marks and empty fields are handled by a custom exception, `InvalidMarksException`.

## How to Run

**Requirements:** JDK 8 or higher.

```
javac StudentResult_MiniProject.java
java StudentResult_MiniProject
```

If your file or class has a different name, use that name in both commands. The file name must match the public class name.

## Sample Report Card

```
----------------------------------------
           STUDENT REPORT CARD
----------------------------------------
Name       : Rahul Patil
Roll No    : 101
Maths    : 88
Physics  : 92
Chemistry : 85
English  : 79
Java     : 95
Total      : 439 / 500
Percentage : 87.80 %
CGPA       : 9.24
Grade      : A+
Result     : PASS
Rank       : 1
----------------------------------------
```

## Project Structure

| Class | Purpose |
|-------|---------|
| `InvalidMarksException` | Custom exception for invalid input |
| `Student` | Stores student data and calculates total, percentage, CGPA, grade and status |
| Main GUI class | Builds the window, handles button clicks, ranks students and saves the file |

## Author

**Yuvraj Ramesh Deshmukh**
Second Year B.Tech Computer Engineering
Zeal College of Engineering and Research, Narhe, Pune
