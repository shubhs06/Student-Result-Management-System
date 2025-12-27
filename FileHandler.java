import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    
    public static final String STUDENT_DATA_FILE = "students.dat";
    public static final String BACKUP_FILE = "students_backup.dat";
    
    public static void saveStudentsToFile(List<Student> students) throws IOException {
        if (students == null) {
            throw new IllegalArgumentException("Students list cannot be null");
        }
        
        createBackup();
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(STUDENT_DATA_FILE))) {
            for (Student student : students) {
                if (student != null) {
                    writer.write(student.toFileString());
                    writer.newLine();
                }
            }
        }
    }
    
    public static List<Student> loadStudentsFromFile() throws IOException {
        List<Student> students = new ArrayList<>();
        File file = new File(STUDENT_DATA_FILE);
        
        if (!file.exists()) {
            return students;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENT_DATA_FILE))) {
            String line;
            int lineNumber = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                
                if (line.isEmpty()) {
                    continue;
                }
                
                try {
                    Student student = Student.fromFileString(line);
                    if (student != null) {
                        students.add(student);
                    } else {
                        System.err.println("Warning: Invalid student data at line " + lineNumber);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing line " + lineNumber + ": " + e.getMessage());
                }
            }
        }
        
        return students;
    }
    
    public static void createBackup() throws IOException {
        File originalFile = new File(STUDENT_DATA_FILE);
        File backupFile = new File(BACKUP_FILE);
        
        if (originalFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(originalFile));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(backupFile))) {
                
                String line;
                while ((line = reader.readLine()) != null) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        }
    }
    
    public static boolean restoreFromBackup() {
        File backupFile = new File(BACKUP_FILE);
        File originalFile = new File(STUDENT_DATA_FILE);
        
        if (!backupFile.exists()) {
            return false;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(backupFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(originalFile))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error restoring from backup: " + e.getMessage());
            return false;
        }
    }
    
    public static void exportToCSV(List<Student> students, String filename) throws IOException {
        if (students == null || filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid parameters for CSV export");
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Student ID,First Name,Last Name,Course,Semester,Math,Physics,Chemistry,CS,English,PE,Total,Percentage,Grade,Status");
            writer.newLine();
            
            for (Student student : students) {
                if (student != null) {
                    writer.write(student.toFileString());
                    writer.newLine();
                }
            }
        }
    }
    
    public static List<Student> importFromCSV(String filename) throws IOException {
        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Filename cannot be null or empty");
        }
        
        List<Student> students = new ArrayList<>();
        File file = new File(filename);
        
        if (!file.exists()) {
            throw new FileNotFoundException("CSV file not found: " + filename);
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String header = reader.readLine();
            
            if (header == null || !header.startsWith("Student ID")) {
                throw new IOException("Invalid CSV file format");
            }
            
            String line;
            int lineNumber = 1;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                
                if (line.isEmpty()) {
                    continue;
                }
                
                try {
                    Student student = Student.fromFileString(line);
                    if (student != null) {
                        students.add(student);
                    } else {
                        System.err.println("Warning: Invalid student data at line " + lineNumber);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing line " + lineNumber + ": " + e.getMessage());
                }
            }
        }
        
        return students;
    }
    
    public static boolean validateFileData(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return false;
        }
        
        try {
            List<Student> students = importFromCSV(filename);
            
            for (Student student : students) {
                if (!GradeCalculator.validateMarks(student.getMarks())) {
                    System.err.println("Invalid marks for student: " + student.getStudentId());
                    return false;
                }
            }
            
            return true;
        } catch (Exception e) {
            System.err.println("File validation error: " + e.getMessage());
            return false;
        }
    }
    
    public static void logError(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("error_log.txt", true))) {
            writer.write(java.time.LocalDateTime.now() + ": " + message);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Failed to write to error log: " + e.getMessage());
        }
    }
}
