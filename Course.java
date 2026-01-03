class Course {
    // Instance variables
    private String courseId;
    private String courseName;
    private int maxStudents;
    private Student[] enrolledStudents;
    private int studentCount;
    private Lecturer lecturer;
    private CourseStatus status;

    // Constants
    private static final int MAX_STUDENTS = 10;

    // Enum
    public enum CourseStatus {
        OPEN,
        FULL,
        CANCELLED,
        COMPLETED
    }

    // No-argument Constructor
    public Course() {
        this.courseId = "UNASSIGNED";
        this.courseName = "UNASSIGNED";
        this.maxStudents = MAX_STUDENTS;
        this.enrolledStudents = Student[MAX_STUDENTS];
        this.studentCount = 0;
        this.lecturer = null;
        this.status = CourseStatus.OPEN;
    }

    // Overloaded Constructor
    public Course(String courseId, String courseName, int maxStudents) {
        this();
        this.courseId = courseId;
        this.courseName = courseName;
        this.maxStudents = maxStudents;
    }


    // Behaviour methods
    public boolean enrolStudent(Student s) {
        if (s == null || s.getStudentId() == null || s.getStudentId().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be null or empty");
        }

        if (status != CourseStatus.OPEN) {
            System.out.println("Course is not open for enrolment");
            return false;
        }

        for (int i = 0; i < studentCount; i++) {
            if(enrolledStudents[i].getStudentId().equals(s.getStudentId())) {
                System.out.println("Student is already enrolled");
                return false;
            }
        }

        if (studentCount >= maxStudents) {
            status = CourseStatus.FULL;
            System.out.println("Course is full");
            return false;
        }

        enrolledStudents[studentCount] = s;
        studentCount++;

        if (studentCount == maxStudents) {
            status = CourseStatus.FULL;
        }

        return true;
    }


    public boolean removeStudent(String studentId) {
        if (studentId == null || studentId.isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be null or empty");
        }

        int index = -1;

        for (int i = 0; i < studentCount; i++) {
            if (enrolledStudents[i].getStudentId().equals(studentId)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Student not found");
            return false;
        }

        for (int j = index; j < studentCount - 1; j++) {
            enrolledStudents[i] = enrolledStudents[i + 1];
        }

        enrolledStudents[studentCount - 1] = null;
        studentCount--;

        if (status == CourseStatus.FULL) {
            status = CourseStatus.OPEN;
        }

        return true;
    }


    public boolean isFull() {
        return studentCount >= maxStudents;
    }


    public boolean completeCourse(String studentId) {
        status = CourseStatus.COMPLETED;
    }



    // Getters
    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public int getEnrolmentCount() {
        return enrolmentCount;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }
}