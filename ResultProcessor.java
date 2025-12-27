public class ResultProcessor {
    
    public static void processStudentResult(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        
        double[] marks = student.getMarks();
        
        if (!GradeCalculator.validateMarks(marks)) {
            throw new IllegalArgumentException("Invalid marks for student: " + student.getStudentId());
        }
        
        double totalMarks = GradeCalculator.calculateTotalMarks(marks);
        double percentage = GradeCalculator.calculatePercentage(totalMarks);
        char grade = GradeCalculator.calculateGrade(percentage);
        
        student.setTotalMarks(totalMarks);
        student.setPercentage(percentage);
        student.setGrade(grade);
        
        if (!GradeCalculator.isPass(marks)) {
            student.setStatus("Failed");
        } else {
            student.setStatus("Passed");
        }
    }
    
    public static void generateResultReport(Student student) {
        if (student == null) return;
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("STUDENT RESULT REPORT");
        System.out.println("=".repeat(60));
        System.out.printf("Student ID: %s\n", student.getStudentId());
        System.out.printf("Name: %s\n", student.getFullName());
        System.out.printf("Course: %s\n", student.getCourse());
        System.out.printf("Semester: %d\n", student.getSemester());
        System.out.println("-".repeat(60));
        
        String[] subjects = {"Mathematics", "Physics", "Chemistry", "Computer Science", "English", "Physical Education"};
        double[] marks = student.getMarks();
        
        System.out.println("Subject-wise Marks:");
        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("%-20s: %.2f/100.00\n", subjects[i], marks[i]);
        }
        
        System.out.println("-".repeat(60));
        System.out.printf("Total Marks: %.2f/%.2f\n", student.getTotalMarks(), GradeCalculator.TOTAL_MAX_MARKS);
        System.out.printf("Percentage: %.2f%%\n", student.getPercentage());
        System.out.printf("Grade: %c (%s)\n", student.getGrade(), GradeCalculator.getGradeDescription(student.getGrade()));
        System.out.printf("Status: %s\n", student.getStatus());
        System.out.println("=".repeat(60));
    }
    
    public static void generateClassSummary(java.util.List<Student> students) {
        if (students == null || students.isEmpty()) {
            System.out.println("No students to generate summary for.");
            return;
        }
        
        int totalStudents = students.size();
        int passedCount = 0;
        int failedCount = 0;
        double totalPercentage = 0.0;
        java.util.Map<Character, Integer> gradeDistribution = new java.util.HashMap<>();
        
        for (Student student : students) {
            if ("Passed".equalsIgnoreCase(student.getStatus())) {
                passedCount++;
            } else {
                failedCount++;
            }
            
            totalPercentage += student.getPercentage();
            char grade = student.getGrade();
            gradeDistribution.put(grade, gradeDistribution.getOrDefault(grade, 0) + 1);
        }
        
        double averagePercentage = totalPercentage / totalStudents;
        double passPercentage = (double) passedCount / totalStudents * 100;
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("CLASS PERFORMANCE SUMMARY");
        System.out.println("=".repeat(60));
        System.out.printf("Total Students: %d\n", totalStudents);
        System.out.printf("Students Passed: %d (%.2f%%)\n", passedCount, passPercentage);
        System.out.printf("Students Failed: %d (%.2f%%)\n", failedCount, 100 - passPercentage);
        System.out.printf("Class Average: %.2f%%\n", averagePercentage);
        
        System.out.println("\nGrade Distribution:");
        char[] grades = {'A', 'B', 'C', 'D', 'E', 'F'};
        for (char grade : grades) {
            int count = gradeDistribution.getOrDefault(grade, 0);
            double percentage = (double) count / totalStudents * 100;
            System.out.printf("Grade %c: %d students (%.2f%%)\n", grade, count, percentage);
        }
        System.out.println("=".repeat(60));
    }
}
