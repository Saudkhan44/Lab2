import java.util.Scanner;

public class StudentGradebook {
    private static final int MAX = 50;
    private static int[] rolls = new int[MAX];
    private static String[] names = new String[MAX];
    private static int[] marks = new int[MAX];
    private static int count = 0;

    // Add Student
    public static void addStudent(int roll, String name, int mark) {
        if (count >= MAX) {
            System.out.println("Gradebook full! Cannot add more students.");
            return;
        }
        rolls[count] = roll;
        names[count] = name;
        marks[count] = mark;
        count++;
        System.out.println("Student added successfully.");
    }

    // Display all students
    public static void displayAll() {
        if (count == 0) {
            System.out.println("No students to display.");
            return;
        }
        System.out.println("Roll\t\tName\t\tMarks\t\tGrade");
        for (int i = 0; i < count; i++) {
            System.out.println(rolls[i] + "\t\t" + names[i] + "\t\t" + marks[i] + "\t\t" + grade(marks[i]));
        }
        System.out.println("\nTotal Students: " + count);
    }

    // Search by Roll
    public static void search(int roll) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (rolls[i] == roll) {
                System.out.println("Found:");
                System.out.println("Roll: " + rolls[i]);
                System.out.println("Name: " + names[i]);
                System.out.println("Marks: " + marks[i]);
                System.out.println("Grade: " + grade(marks[i]));
                found = true;
                break;
            }
        }
        if (!found) System.out.println("No record found.");
    }

    // Search by Name (overloaded)
    public static void search(String name) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                System.out.println("Found:");
                System.out.println("Roll: " + rolls[i]);
                System.out.println("Name: " + names[i]);
                System.out.println("Marks: " + marks[i]);
                System.out.println("Grade: " + grade(marks[i]));
                found = true;
                break; // early exit
            }
        }
        if (!found) System.out.println("No record found.");
    }

    // Compute average
    public static double computeAverage(int[] marks, int count) {
        if (count == 0) return 0;
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += marks[i];
        }
        return (double) sum / count;
    }

    // Find grade
    public static String grade(int marks) {
        if (marks >= 85) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 50) return "C";
        else return "F";
    }

    // Find topper
    public static void topper() {
        if (count == 0) {
            System.out.println("No students in class.");
            return;
        }
        int topIndex = 0;
        for (int i = 1; i < count; i++) {
            if (marks[i] > marks[topIndex]) {
                topIndex = i;
            }
        }
        System.out.println("Topper:");
        System.out.println("Roll: " + rolls[topIndex]);
        System.out.println("Name: " + names[topIndex]);
        System.out.println("Marks: " + marks[topIndex]);
        System.out.println("Grade: " + grade(marks[topIndex]));
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Student Gradebook Manager ====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All");
            System.out.println("3. Search Student (by Roll / by Name)");
            System.out.println("4. Class Average & Topper");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll: (numbers only)");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    int mark;
                    while (true) {
                        System.out.print("Enter Marks (0-100): ");
                        mark = sc.nextInt();
                        if (mark >= 0 && mark <= 100) {
                            break;
                        } else {
                            System.out.println("Invalid marks! Please enter 0–100.");
                            continue;
                        }
                    }
                    addStudent(roll, name, mark);
                    continue;

                case 2:
                    displayAll();
                    continue;

                case 3:
                    System.out.println("Search by: 1. Roll   2. Name");
                    int option = sc.nextInt();
                    sc.nextLine();
                    if (option == 1) {
                        System.out.print("Enter Roll to search: ");
                        int r = sc.nextInt();
                        search(r);
                    } else if (option == 2) {
                        System.out.print("Enter Name to search: ");
                        String n = sc.nextLine();
                        search(n);
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    continue;

                case 4:
                    System.out.println("==== Class Average & Topper ====");
                    double avg = computeAverage(marks, count);
                    System.out.printf("Class Average: %.2f\n", avg);
                    topper();
                    continue;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
                    continue;
            }
            break; // exit program
        }

        sc.close();
    }
}
