import java.util.*;
import java.util.stream.Collectors;
import java.io.IOException;

public class StudentManagementSystem {
    
    private List<Student> students;
    private Map<String, Student> studentMap;
    
    public StudentManagementSystem() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
        loadStudents();
    }
    
    public void addStudent(Student student) throws StudentManagementException {
        if (student == null) {
            throw new StudentManagementException.InvalidStudentDataException("Student cannot be null");
        }
        
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            throw new StudentManagementException.InvalidStudentDataException("Student ID cannot be empty");
        }
        
        if (studentMap.containsKey(student.getStudentId())) {
            throw new StudentManagementException.DuplicateStudentException(
                "Student with ID " + student.getStudentId() + " already exists");
        }
        
        if (!GradeCalculator.validateMarks(student.getMarks())) {
            throw new StudentManagementException.InvalidMarksException("Invalid marks for student");
        }
        
        ResultProcessor.processStudentResult(student);
        students.add(student);
        studentMap.put(student.getStudentId(), student);
        
        try {
            saveStudents();
        } catch (Exception e) {
            students.remove(students.size() - 1);
            studentMap.remove(student.getStudentId());
            throw new StudentManagementException.FileOperationException("Failed to save student data", e);
        }
    }
    
    public Student getStudent(String studentId) throws StudentManagementException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new StudentManagementException.InvalidStudentDataException("Student ID cannot be empty");
        }
        
        Student student = studentMap.get(studentId);
        if (student == null) {
            throw new StudentManagementException.StudentNotFoundException(
                "Student with ID " + studentId + " not found");
        }
        
        return student;
    }
    
    public void updateStudent(Student student) throws StudentManagementException {
        if (student == null) {
            throw new StudentManagementException.InvalidStudentDataException("Student cannot be null");
        }
        
        if (!studentMap.containsKey(student.getStudentId())) {
            throw new StudentManagementException.StudentNotFoundException(
                "Student with ID " + student.getStudentId() + " not found");
        }
        
        if (!GradeCalculator.validateMarks(student.getMarks())) {
            throw new StudentManagementException.InvalidMarksException("Invalid marks for student");
        }
        
        ResultProcessor.processStudentResult(student);
        
        int index = -1;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(student.getStudentId())) {
                index = i;
                break;
            }
        }
        
        if (index != -1) {
            students.set(index, student);
            studentMap.put(student.getStudentId(), student);
            
            try {
                saveStudents();
            } catch (Exception e) {
                throw new StudentManagementException.FileOperationException("Failed to save updated student data", e);
            }
        }
    }
    
    public void deleteStudent(String studentId) throws StudentManagementException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new StudentManagementException.InvalidStudentDataException("Student ID cannot be empty");
        }
        
        if (!studentMap.containsKey(studentId)) {
            throw new StudentManagementException.StudentNotFoundException(
                "Student with ID " + studentId + " not found");
        }
        
        Student removedStudent = studentMap.remove(studentId);
        students.removeIf(s -> s.getStudentId().equals(studentId));
        
        try {
            saveStudents();
        } catch (Exception e) {
            students.add(removedStudent);
            studentMap.put(studentId, removedStudent);
            throw new StudentManagementException.FileOperationException("Failed to save after deletion", e);
        }
    }
    
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    public List<Student> getStudentsByCourse(String course) {
        if (course == null || course.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        return students.stream()
                .filter(s -> course.equalsIgnoreCase(s.getCourse()))
                .collect(Collectors.toList());
    }
    
    public List<Student> getStudentsBySemester(int semester) {
        return students.stream()
                .filter(s -> s.getSemester() == semester)
                .collect(Collectors.toList());
    }
    
    public List<Student> getFailedStudents() {
        return students.stream()
                .filter(s -> "Failed".equalsIgnoreCase(s.getStatus()))
                .collect(Collectors.toList());
    }
    
    public List<Student> getPassedStudents() {
        return students.stream()
                .filter(s -> "Passed".equalsIgnoreCase(s.getStatus()))
                .collect(Collectors.toList());
    }
    
    public List<Student> getTopPerformers(int count) {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getPercentage).reversed())
                .limit(count)
                .collect(Collectors.toList());
    }
    
    public Map<Character, Integer> getGradeDistribution() {
        Map<Character, Integer> distribution = new HashMap<>();
        
        for (char grade : new char[]{'A', 'B', 'C', 'D', 'E', 'F'}) {
            distribution.put(grade, 0);
        }
        
        for (Student student : students) {
            char grade = student.getGrade();
            distribution.put(grade, distribution.getOrDefault(grade, 0) + 1);
        }
        
        return distribution;
    }
    
    public double getAveragePercentage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        
        double total = students.stream()
                .mapToDouble(Student::getPercentage)
                .sum();
        
        return total / students.size();
    }
    
    public int getTotalStudents() {
        return students.size();
    }
    
    public int getPassCount() {
        return (int) students.stream()
                .filter(s -> "Passed".equalsIgnoreCase(s.getStatus()))
                .count();
    }
    
    public int getFailCount() {
        return (int) students.stream()
                .filter(s -> "Failed".equalsIgnoreCase(s.getStatus()))
                .count();
    }
    
    public void loadStudents() {
        try {
            List<Student> loadedStudents = FileHandler.loadStudentsFromFile();
            students.clear();
            studentMap.clear();
            
            for (Student student : loadedStudents) {
                students.add(student);
                studentMap.put(student.getStudentId(), student);
            }
            
        } catch (Exception e) {
            System.err.println("Warning: Could not load student data: " + e.getMessage());
            FileHandler.logError("Failed to load student data: " + e.getMessage());
        }
    }
    
    public void saveStudents() throws StudentManagementException {
        try {
            FileHandler.saveStudentsToFile(students);
        } catch (IOException e) {
            throw new StudentManagementException.FileOperationException("Failed to save student data", e);
        }
    }
    
    public void exportToCSV(String filename) throws StudentManagementException {
        try {
            FileHandler.exportToCSV(students, filename);
        } catch (IOException e) {
            throw new StudentManagementException.FileOperationException("Failed to export to CSV", e);
        }
    }
    
    public void importFromCSV(String filename) throws StudentManagementException {
        try {
            List<Student> importedStudents = FileHandler.importFromCSV(filename);
            
            for (Student student : importedStudents) {
                if (!studentMap.containsKey(student.getStudentId())) {
                    ResultProcessor.processStudentResult(student);
                    students.add(student);
                    studentMap.put(student.getStudentId(), student);
                }
            }
            
            saveStudents();
            
        } catch (IOException e) {
            throw new StudentManagementException.FileOperationException("Failed to import from CSV", e);
        }
    }
    
    public boolean restoreFromBackup() {
        boolean restored = FileHandler.restoreFromBackup();
        if (restored) {
            loadStudents();
        }
        return restored;
    }
}
