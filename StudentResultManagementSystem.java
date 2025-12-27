import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class StudentResultManagementSystem {
    
    private static StudentManagementSystem sms;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        sms = new StudentManagementSystem();
        scanner = new Scanner(System.in);
        
        System.out.println("=".repeat(60));
        System.out.println("STUDENT RESULT MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60));
        
        boolean running = true;
        
        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        addNewStudent();
                        break;
                    case 2:
                        viewStudentDetails();
                        break;
                    case 3:
                        updateStudentMarks();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        viewAllStudents();
                        break;
                    case 6:
                        generateClassReport();
                        break;
                    case 7:
                        searchStudents();
                        break;
                    case 8:
                        exportData();
                        break;
                    case 9:
                        importData();
                        break;
                    case 10:
                        systemStatistics();
                        break;
                    case 11:
                        restoreBackup();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using Student Result Management System!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
                
                if (running) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                }
                
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
                FileHandler.logError("UI Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. Add New Student");
        System.out.println("2. View Student Details");
        System.out.println("3. Update Student Marks");
        System.out.println("4. Delete Student");
        System.out.println("5. View All Students");
        System.out.println("6. Generate Class Report");
        System.out.println("7. Search Students");
        System.out.println("8. Export Data to CSV");
        System.out.println("9. Import Data from CSV");
        System.out.println("10. System Statistics");
        System.out.println("11. Restore from Backup");
        System.out.println("0. Exit");
        System.out.println("=".repeat(60));
    }
    
    private static void addNewStudent() {
        try {
            System.out.println("\n--- ADD NEW STUDENT ---");
            
            String studentId = getStringInput("Enter Student ID: ");
            String firstName = getStringInput("Enter First Name: ");
            String lastName = getStringInput("Enter Last Name: ");
            String course = getStringInput("Enter Course: ");
            int semester = getIntInput("Enter Semester: ");
            
            double[] marks = new double[6];
            String[] subjects = {"Mathematics", "Physics", "Chemistry", "Computer Science", "English", "Physical Education"};
            
            System.out.println("\nEnter marks (out of 100):");
            for (int i = 0; i < subjects.length; i++) {
                marks[i] = getDoubleInput(subjects[i] + ": ");
            }
            
            Student student = new Student(studentId, firstName, lastName, course, semester);
            student.setMarks(marks);
            
            sms.addStudent(student);
            
            System.out.println("\nStudent added successfully!");
            ResultProcessor.generateResultReport(student);
            
        } catch (StudentManagementException e) {
            System.err.println("Error adding student: " + e.getMessage());
        }
    }
    
    private static void viewStudentDetails() {
        try {
            System.out.println("\n--- VIEW STUDENT DETAILS ---");
            String studentId = getStringInput("Enter Student ID: ");
            
            Student student = sms.getStudent(studentId);
            ResultProcessor.generateResultReport(student);
            
        } catch (StudentManagementException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    private static void updateStudentMarks() {
        try {
            System.out.println("\n--- UPDATE STUDENT MARKS ---");
            String studentId = getStringInput("Enter Student ID: ");
            
            Student student = sms.getStudent(studentId);
            
            System.out.println("Current marks:");
            String[] subjects = {"Mathematics", "Physics", "Chemistry", "Computer Science", "English", "Physical Education"};
            double[] marks = student.getMarks();
            
            for (int i = 0; i < subjects.length; i++) {
                System.out.printf("%s: %.2f\n", subjects[i], marks[i]);
            }
            
            System.out.println("\nEnter new marks (out of 100):");
            for (int i = 0; i < subjects.length; i++) {
                marks[i] = getDoubleInput(subjects[i] + ": ");
            }
            
            student.setMarks(marks);
            sms.updateStudent(student);
            
            System.out.println("\nStudent marks updated successfully!");
            ResultProcessor.generateResultReport(student);
            
        } catch (StudentManagementException e) {
            System.err.println("Error updating student: " + e.getMessage());
        }
    }
    
    private static void deleteStudent() {
        try {
            System.out.println("\n--- DELETE STUDENT ---");
            String studentId = getStringInput("Enter Student ID: ");
            
            Student student = sms.getStudent(studentId);
            System.out.println("Student to delete: " + student.getFullName());
            
            String confirm = getStringInput("Are you sure you want to delete this student? (yes/no): ");
            if ("yes".equalsIgnoreCase(confirm)) {
                sms.deleteStudent(studentId);
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } catch (StudentManagementException e) {
            System.err.println("Error deleting student: " + e.getMessage());
        }
    }
    
    private static void viewAllStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        List<Student> students = sms.getAllStudents();
        
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        System.out.printf("%-15s %-20s %-15s %-10s %-10s %-8s %-8s\n", 
                "Student ID", "Name", "Course", "Semester", "Total", "Percentage", "Grade");
        System.out.println("-".repeat(90));
        
        for (Student student : students) {
            System.out.printf("%-15s %-20s %-15s %-10d %-10.2f %-8.2f %-8c\n",
                    student.getStudentId(),
                    student.getFullName(),
                    student.getCourse(),
                    student.getSemester(),
                    student.getTotalMarks(),
                    student.getPercentage(),
                    student.getGrade());
        }
        
        System.out.println("\nTotal Students: " + students.size());
    }
    
    private static void generateClassReport() {
        System.out.println("\n--- CLASS REPORT ---");
        List<Student> students = sms.getAllStudents();
        ResultProcessor.generateClassSummary(students);
    }
    
    private static void searchStudents() {
        System.out.println("\n--- SEARCH STUDENTS ---");
        System.out.println("1. Search by Course");
        System.out.println("2. Search by Semester");
        System.out.println("3. View Passed Students");
        System.out.println("4. View Failed Students");
        System.out.println("5. View Top Performers");
        
        int choice = getIntInput("Enter search option: ");
        
        switch (choice) {
            case 1:
                searchByCourse();
                break;
            case 2:
                searchBySemester();
                break;
            case 3:
                viewPassedStudents();
                break;
            case 4:
                viewFailedStudents();
                break;
            case 5:
                viewTopPerformers();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void searchByCourse() {
        String course = getStringInput("Enter course name: ");
        List<Student> students = sms.getStudentsByCourse(course);
        displayStudentList(students, "Students in " + course);
    }
    
    private static void searchBySemester() {
        int semester = getIntInput("Enter semester: ");
        List<Student> students = sms.getStudentsBySemester(semester);
        displayStudentList(students, "Students in Semester " + semester);
    }
    
    private static void viewPassedStudents() {
        List<Student> students = sms.getPassedStudents();
        displayStudentList(students, "Passed Students");
    }
    
    private static void viewFailedStudents() {
        List<Student> students = sms.getFailedStudents();
        displayStudentList(students, "Failed Students");
    }
    
    private static void viewTopPerformers() {
        int count = getIntInput("Enter number of top performers to display: ");
        List<Student> students = sms.getTopPerformers(count);
        displayStudentList(students, "Top " + count + " Performers");
    }
    
    private static void displayStudentList(List<Student> students, String title) {
        System.out.println("\n--- " + title + " ---");
        
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        System.out.printf("%-15s %-20s %-10s %-10s %-8s\n", 
                "Student ID", "Name", "Percentage", "Grade", "Status");
        System.out.println("-".repeat(65));
        
        for (Student student : students) {
            System.out.printf("%-15s %-20s %-10.2f %-8c %-8s\n",
                    student.getStudentId(),
                    student.getFullName(),
                    student.getPercentage(),
                    student.getGrade(),
                    student.getStatus());
        }
        
        System.out.println("\nTotal: " + students.size() + " students");
    }
    
    private static void exportData() {
        try {
            String filename = getStringInput("Enter filename for export (e.g., export.csv): ");
            sms.exportToCSV(filename);
            System.out.println("Data exported successfully to " + filename);
        } catch (StudentManagementException e) {
            System.err.println("Error exporting data: " + e.getMessage());
        }
    }
    
    private static void importData() {
        try {
            String filename = getStringInput("Enter filename to import (e.g., import.csv): ");
            sms.importFromCSV(filename);
            System.out.println("Data imported successfully from " + filename);
        } catch (StudentManagementException e) {
            System.err.println("Error importing data: " + e.getMessage());
        }
    }
    
    private static void systemStatistics() {
        System.out.println("\n--- SYSTEM STATISTICS ---");
        System.out.println("Total Students: " + sms.getTotalStudents());
        System.out.println("Passed Students: " + sms.getPassCount());
        System.out.println("Failed Students: " + sms.getFailCount());
        System.out.printf("Class Average: %.2f%%\n", sms.getAveragePercentage());
        
        System.out.println("\nGrade Distribution:");
        var gradeDist = sms.getGradeDistribution();
        for (char grade : new char[]{'A', 'B', 'C', 'D', 'E', 'F'}) {
            System.out.printf("Grade %c: %d students\n", grade, gradeDist.getOrDefault(grade, 0));
        }
    }
    
    private static void restoreBackup() {
        System.out.println("\n--- RESTORE BACKUP ---");
        String confirm = getStringInput("Are you sure you want to restore from backup? This will replace current data. (yes/no): ");
        
        if ("yes".equalsIgnoreCase(confirm)) {
            if (sms.restoreFromBackup()) {
                System.out.println("Backup restored successfully!");
            } else {
                System.out.println("No backup found or restore failed.");
            }
        } else {
            System.out.println("Restore cancelled.");
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
                scanner.nextLine();
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (value >= 0 && value <= 100) {
                    return value;
                } else {
                    System.out.println("Marks must be between 0 and 100!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }
}
