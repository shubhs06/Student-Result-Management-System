# Student Result Management System

A comprehensive Java application for managing student records with file I/O, OOP principles, exception handling, and collections.

## Features

### Core Functionality
- **Student Management**: Add, view, update, and delete student records
- **Result Processing**: Automatic grade calculation and result generation
- **File Operations**: Save/load data with backup and CSV import/export
- **Search & Filter**: Search by course, semester, grade, or performance
- **Statistics**: Class performance reports and analytics

### Technical Implementation
- **OOP Design**: Modular classes with encapsulation and inheritance
- **Exception Handling**: Custom exceptions with proper error logging
- **Collections**: ArrayList and HashMap for efficient data storage
- **File I/O**: Buffered readers/writers with validation
- **Validation**: Input validation and data integrity checks

## System Architecture

### Classes Overview

1. **Student.java**: Model class representing student data
   - Personal information (ID, name, course, semester)
   - Academic data (marks for 6 subjects, total, percentage, grade)
   - Serialization methods for file storage

2. **GradeCalculator.java**: Static utility for grade calculations
   - Grade mapping based on percentage
   - Total and percentage calculations
   - Pass/fail determination
   - Mark validation

3. **ResultProcessor.java**: Result generation and reporting
   - Process student results
   - Generate individual student reports
   - Create class performance summaries

4. **FileHandler.java**: File operations and data persistence
   - Save/load student data
   - Backup and restore functionality
   - CSV import/export
   - Data validation

5. **StudentManagementException.java**: Custom exception hierarchy
   - InvalidStudentDataException
   - FileOperationException
   - DuplicateStudentException
   - StudentNotFoundException
   - InvalidMarksException

6. **StudentManagementSystem.java**: Core business logic
   - CRUD operations with validation
   - Search and filter methods
   - Statistics and analytics
   - Data persistence management

7. **StudentResultManagementSystem.java**: User interface
   - Console-based menu system
   - Input validation and error handling
   - Interactive operations

## Grade System

| Percentage | Grade | Description |
|------------|-------|-------------|
| 90-100%    | A     | Excellent   |
| 80-89%     | B     | Very Good   |
| 70-79%     | C     | Good        |
| 60-69%     | D     | Average     |
| 50-59%     | E     | Satisfactory|
| Below 50%  | F     | Fail        |

## Subject Structure

The system handles 6 subjects per student:
1. Mathematics
2. Physics
3. Chemistry
4. Computer Science
5. English
6. Physical Education

Each subject is marked out of 100 points.

## File Format

### Data File (students.dat)
```
StudentID,FirstName,LastName,Course,Semester,Math,Physics,Chemistry,CS,English,PE,Total,Percentage,Grade,Status
```

### Backup File (students_backup.dat)
Automatic backup created before each save operation.

## Usage

### Compilation
```bash
javac *.java
```

### Running the Application
```bash
java StudentResultManagementSystem
```

### Main Menu Options
1. Add New Student
2. View Student Details
3. Update Student Marks
4. Delete Student
5. View All Students
6. Generate Class Report
7. Search Students
8. Export Data to CSV
9. Import Data from CSV
10. System Statistics
11. Restore from Backup
0. Exit

## Data Validation

- Student ID uniqueness check
- Mark range validation (0-100)
- Required field validation
- File format validation
- Data integrity checks

## Error Handling

- Custom exception hierarchy for different error types
- Graceful error recovery
- Error logging to file
- User-friendly error messages
- Data rollback on failed operations

## Search Capabilities

- By Course
- By Semester
- Passed Students
- Failed Students
- Top Performers
- Grade Distribution

## Import/Export

- CSV format support
- Data validation during import
- Backup creation before operations
- Error reporting for invalid data

## System Requirements

- Java 8 or higher
- 2MB disk space for data files
- Console/terminal access

## Security Features

- Automatic backup creation
- Data validation
- Error logging
- Safe file operations
- Input sanitization

This system provides a complete solution for student result management with robust error handling, data persistence, and comprehensive reporting capabilities.
