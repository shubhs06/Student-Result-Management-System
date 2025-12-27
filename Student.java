import java.util.Objects;

public class Student {
    private String studentId;
    private String firstName;
    private String lastName;
    private String course;
    private int semester;
    private double[] marks;
    private double totalMarks;
    private double percentage;
    private char grade;
    private String status;

    public Student() {
        this.marks = new double[6];
        this.status = "Active";
    }

    public Student(String studentId, String firstName, String lastName, String course, int semester) {
        this();
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.course = course;
        this.semester = semester;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double[] getMarks() {
        return marks;
    }

    public void setMarks(double[] marks) {
        if (marks != null && marks.length == 6) {
            this.marks = marks.clone();
        }
    }

    public double getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(double totalMarks) {
        this.totalMarks = totalMarks;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public char getGrade() {
        return grade;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMark(int subjectIndex, double mark) {
        if (subjectIndex >= 0 && subjectIndex < marks.length) {
            this.marks[subjectIndex] = mark;
        }
    }

    public double getMark(int subjectIndex) {
        if (subjectIndex >= 0 && subjectIndex < marks.length) {
            return marks[subjectIndex];
        }
        return 0.0;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return String.format("Student[ID: %s, Name: %s, Course: %s, Semester: %d, Total: %.2f, Percentage: %.2f, Grade: %c]",
                studentId, getFullName(), course, semester, totalMarks, percentage, grade);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append(studentId).append(",")
          .append(firstName).append(",")
          .append(lastName).append(",")
          .append(course).append(",")
          .append(semester).append(",");
        
        for (double mark : marks) {
            sb.append(mark).append(",");
        }
        
        sb.append(totalMarks).append(",")
          .append(percentage).append(",")
          .append(grade).append(",")
          .append(status);
        
        return sb.toString();
    }

    public static Student fromFileString(String fileString) {
        String[] parts = fileString.split(",");
        if (parts.length < 14) return null;

        try {
            Student student = new Student();
            student.studentId = parts[0];
            student.firstName = parts[1];
            student.lastName = parts[2];
            student.course = parts[3];
            student.semester = Integer.parseInt(parts[4]);
            
            student.marks = new double[6];
            for (int i = 0; i < 6; i++) {
                student.marks[i] = Double.parseDouble(parts[5 + i]);
            }
            
            student.totalMarks = Double.parseDouble(parts[11]);
            student.percentage = Double.parseDouble(parts[12]);
            student.grade = parts[13].charAt(0);
            
            if (parts.length > 14) {
                student.status = parts[14];
            }
            
            return student;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
