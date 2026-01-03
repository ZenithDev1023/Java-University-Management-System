// Main program
import java.util.Scanner;

class UniversityApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        University university = new University("My University");

        try {
            while (true) {
                System.out.println("\n--- University Menu ---");
                System.out.println("1. Add student");
                System.out.println("2. Add lecturer");
                System.out.println("3. Add course");
                System.out.println("4. Enrol student in course");
                System.out.println("5. Drop student from course");
                System.out.println("6. Complete course");
                System.out.println("7. View student transcript");
                System.out.println("0. Exit");

                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                    System.out.print("Enter student ID: ");
                    String studentId = scanner.nextLine();

                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter student age: ");
                    int age = Integer.parseInt(scanner.nextLine());

                    Student students = new Student(studentId, name, age);

                    if (university.addStudent(student)) {
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Student wasn't addded successfully");
                    }

                } else if (choice.equals("2")) {
                    System.out.print("Enter lecturer ID: ");
                    String lecturerId = scanner.nextLine();

                    System.out.print("Enter lecturer name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter lecturer department: ");
                    String department = scanner.nextLine();

                    Lecturer lecturers = new Lectuer(lecturerId, name, department);

                    if (university.addLecturer(lecturer)) {
                        System.out.println("Lecturer added successfully!");
                    } else {
                        System.out.println("Lecturer wasn't added successfully");
                    }

                } else if (choice.equals("3")) {
                    System.out.print("Enter course ID: ");
                    String courseId = scanner.nextLine();

                    System.out.print("Enter course name: ");
                    String courseName = scanner.nextLine();

                    System.out.print("Enter max students: ");
                    int maxStudents = Integer.parseInt(scanner.nextLine());

                    Course courses = new Course(courseId, courseName, maxStudents);

                    if (university.addCourse(courses)) {
                        System.out.println("Course added successfully");
                    } else {
                        System.out.println("Course not added successfully")
                    }

                    
                } else if (choice.equals("4")) {
                    System.out.print("Enter students ID: ");
                    String studentId = scanner.nextLine();

                    System.out.print("Enter courses ID: ");
                    String courseId = scanner.nextLine();

                    if (university.enrolStudentInCourse(studentId, courseid)) {
                        System.out.println("Student was enrolled successfully!");

                    } else {
                        System.out.println("Student wasn't enrolled successfully");
                    }
                    
                } else if (choice.equals("5")) {
                    System.out.print("Enter students ID: ");
                    String studentId = scanner.nextLine();

                    System.out.print("Enter courses ID: ");
                    String courseId = scanner.nextLine();

                    if (university.dropStudentFromCourse(studentId, courseId)) {
                        System.out.println("Student was dropped successfully!");

                    } else {
                        System.out.println("Student wasn't dropped successfully");
                    }

                    
                } else if (choice.equals("6")) {
                    System.out.print("Enter course ID: ");
                    String courseId = scanner.nextLine();

                    if (university.completeCourse(courseId)) {
                        System.out.println("Course was completed successfully!");

                    } else {
                        System.out.println("Course wasn't completed successfully");
                    }
                    
                } else if (choice.equals("7")) {
                    System.out.print("Enter student ID: ");
                    String studentId = scanner.nextLine();

                    for (int i = 0; i < university.getStudentCount(); i++) {
                        if (university.findStudentById(studentId)) {
                            System.out.println("Transcript printed above (handled by Student)");
                            break;
                        }
                    }
                    
                } else if (choice.equals("0")) {
                    System.out.println("Exiting...");
                    break;
                    
                } else {
                    System.out.println("Invalid choice.");
                }

            }

        } catch (Exception e) {
            System.out.println("Error!" + e.getMessage());
        }

        scanner.close();
    }
}