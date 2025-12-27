public class GradeCalculator {
    
    public static final double MAX_MARKS_PER_SUBJECT = 100.0;
    public static final int NUMBER_OF_SUBJECTS = 6;
    public static final double TOTAL_MAX_MARKS = MAX_MARKS_PER_SUBJECT * NUMBER_OF_SUBJECTS;
    
    public static char calculateGrade(double percentage) {
        if (percentage >= 90) return 'A';
        else if (percentage >= 80) return 'B';
        else if (percentage >= 70) return 'C';
        else if (percentage >= 60) return 'D';
        else if (percentage >= 50) return 'E';
        else return 'F';
    }
    
    public static String getGradeDescription(char grade) {
        switch (grade) {
            case 'A': return "Excellent";
            case 'B': return "Very Good";
            case 'C': return "Good";
            case 'D': return "Average";
            case 'E': return "Satisfactory";
            case 'F': return "Fail";
            default: return "Unknown";
        }
    }
    
    public static double calculateTotalMarks(double[] marks) {
        if (marks == null || marks.length != NUMBER_OF_SUBJECTS) {
            throw new IllegalArgumentException("Invalid marks array");
        }
        
        double total = 0.0;
        for (double mark : marks) {
            if (mark < 0 || mark > MAX_MARKS_PER_SUBJECT) {
                throw new IllegalArgumentException("Mark out of range: " + mark);
            }
            total += mark;
        }
        return total;
    }
    
    public static double calculatePercentage(double totalMarks) {
        return (totalMarks / TOTAL_MAX_MARKS) * 100.0;
    }
    
    public static boolean isPass(double[] marks) {
        if (marks == null || marks.length != NUMBER_OF_SUBJECTS) {
            return false;
        }
        
        for (double mark : marks) {
            if (mark < 40.0) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean validateMarks(double[] marks) {
        if (marks == null || marks.length != NUMBER_OF_SUBJECTS) {
            return false;
        }
        
        for (double mark : marks) {
            if (mark < 0 || mark > MAX_MARKS_PER_SUBJECT) {
                return false;
            }
        }
        return true;
    }
}
