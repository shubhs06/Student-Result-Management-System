public class StudentManagementException extends Exception {
    
    public StudentManagementException(String message) {
        super(message);
    }
    
    public StudentManagementException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static class InvalidStudentDataException extends StudentManagementException {
        public InvalidStudentDataException(String message) {
            super(message);
        }
    }
    
    public static class FileOperationException extends StudentManagementException {
        public FileOperationException(String message) {
            super(message);
        }
        
        public FileOperationException(String message, Throwable cause) {
            super(message, cause);
        }
    }
    
    public static class DuplicateStudentException extends StudentManagementException {
        public DuplicateStudentException(String message) {
            super(message);
        }
    }
    
    public static class StudentNotFoundException extends StudentManagementException {
        public StudentNotFoundException(String message) {
            super(message);
        }
    }
    
    public static class InvalidMarksException extends StudentManagementException {
        public InvalidMarksException(String message) {
            super(message);
        }
    }
}
