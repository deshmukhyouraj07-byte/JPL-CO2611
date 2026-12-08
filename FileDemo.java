import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileDemo {
    static String fileName = "data.txt";
    static Scanner sc = new Scanner(System.in);

    static void writeFile(boolean append) {
        try {
            FileWriter fw = new FileWriter(fileName, append);
            System.out.print("Enter text: ");
            String text = sc.nextLine();
            fw.write(text + "\n");
            fw.close();
            System.out.println("Data saved");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void readFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            int lines = 0;
            System.out.println("File content:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                lines++;
            }
            br.close();
            System.out.println("Total lines: " + lines);
        } catch (IOException e) {
            System.out.println("File not found or cannot be read");
        }
    }

    static void fileInfo() {
        File f = new File(fileName);
        if (f.exists()) {
            System.out.println("Name: " + f.getName());
            System.out.println("Path: " + f.getAbsolutePath());
            System.out.println("Size: " + f.length() + " bytes");
            System.out.println("Readable: " + f.canRead());
            System.out.println("Writable: " + f.canWrite());
        } else {
            System.out.println("File does not exist");
        }
    }

    static void deleteFile() {
        File f = new File(fileName);
        if (f.delete()) {
            System.out.println("File deleted");
        } else {
            System.out.println("File not found");
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println();
            System.out.println("1. Write to file");
            System.out.println("2. Append to file");
            System.out.println("3. Read file");
            System.out.println("4. File information");
            System.out.println("5. Delete file");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1:
                    writeFile(false);
                    break;
                case 2:
                    writeFile(true);
                    break;
                case 3:
                    readFile();
                    break;
                case 4:
                    fileInfo();
                    break;
                case 5:
                    deleteFile();
                    break;
                case 6:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }
}
