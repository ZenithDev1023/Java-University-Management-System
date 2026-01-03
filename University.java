class University {
    // Instance variables
    private String name;
    private Student[] students;
    private Lecturer[] lecturers;
    private Course[] courses;
    private Enrolment[] enrolments;

    private int studentCount;
    private int lecturerCount;
    private int courseCount;
    private int enrolmentCount;

    private static final int MAX_STUDENTS = 100;
    private static final int MAX_LECTURERS = 50;
    private static final int MAX_COURSES = 50;
    private static final int MAX_ENROLMENTS = 500;

    // No-argument Contructor
    public University() {
        this.name = "UNASSIGNED";
        this.students = new Student[MAX_STUDENTS];
        this.lecturers = new Lectuer[MAX_LECTURERS];
        this.courses = new Course[MAX_COURSES];
        this.enrolments = new Enrolment[MAX_COURSES];

        this.studentCount = 0;
        this.lecturerCount = 0;
        this.courseCount = 0;
        this.enrolmentCount = 0;
    }

    public University(String name) {
        this();
        this.name = name;
    }


    // Behaviour methods
    public boolean addStudent(Student s) {
        if (s == null || s.getStudentId() == null || s.getStudentId().isEmpty()) {
            throw new IllegalArgumentException("Student or student ID cannot be null or empty");
        }

        if (studentCount >= students.length) {
            System.out.println("Student count is at max capacity");
            return false;
        }

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equals(s.getStudentId())) {
                System.out.println("Student is already added");
                return false;
            }
        }

        students[studentCount++] = s
        return true;
    }


    public boolean addLecturer(Lecturer l) {
        if (l == null || l.getLecturerId() == null || l.getLecturerId().isEmpty()) {
            throw new IllegalArgumentException("Lecturer or lecturer ID cannot be null or empty");
        }

        if (lecturerCount >= lecturers.length) {
            System.out.println("Lecturer count is at max capacity");
            return false;
        }

        for (int i = 0; i < lecturerCount; i++) {
            if (lecturers[i].getLecturerId().equals(l.getLecturerId())) {
                System.out.println("Lecturer is already added");
                return false;
            }
        }

        lecturers[lecturerCount++] = l;
        return true;
    }


    public boolean addCourse(Course c) {
        if (c == null || c.getCourseId() == null || c.getCourseId().isEmpty()) {
            throw new IllegalArgumentException("Course or course ID cannot be null or empty");
        }

        if (courseCount >= courses.length) {
            System.out.println("Course count is at max capacity");
            return false;
        }

        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId().equals(c.getCourseId())) {
                System.out.println("Course is already added");
                return false;
            }
        }

        courses[courseCount++] = c;
        return false; 
    }


    public boolean enrolStudentInCourse(String studentsId, String coursesId) {
        if (studentsId == null || studentsId.isEmpty() || 
            coursesId == null || coursesId.isEmpty()) {
            throw new IllegalArgumentException("Student ID or Course ID cannot be null or empty");
        }

        Student student = null;
        Course course = null;

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equals(studentsId)) {
                student = students[i];
                break;
            }
        }

        if (student == null) {
            System.out.print("Student not found");
            return false;
        }

        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId().equals(courseId)) {
                course = courses[i];
                break;
            }
        }

        if (course == null) {
            System.out.println("Course not found");
            return false;
        }

        return student.enrolInCourse(course);
    }


    public boolean dropStudentFromCourse(String studentsId, String coursesId) {
        if (studentsId == null || studentsId.isEmpty() ||
            coursesId == null || coursesId.isEmpty()) {
                throw new IllegalArgumentException('Student or Course ID cannot eb null or empty');
        }

        Student student = null;

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentsId().equals(studentsId)) {
                student = students[i];
                break;
            }
        }

        if (student == null) {
            System.out.println('Student not found');
            return false;
        }

        return student.dropCourse(courseId);
    }


    public boolean completeCourse(String courseId) {
        if (courseId == null || courseId.isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be null or empty");
        }

        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId().equals(courseId)) {
                courses[i].completeCourse();
                return true;
            }
        }

        System.out.println("Course not found");
        return false;
    }


    public boolean findStudentById(String studentId) {
        if (studentId == null || studentId.isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be null or empty");
        } 

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equals(studentId)) {
                return true;
            }
        }
        
        System.out.println("Student not found");
        return false;
    }


    public boolean findCourseById(String courseId) {
        if (courseId == null || courseId.isEmpty()) {
            throw new IllegalArgumentException("Course cannot be null or empty");
        }

        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseId().equals(courseId)) {
                return true;
            }
        }
        
        System.out.println("Course not found");
        return false;
    }


    // Getters
    public String getName() {
        return name;
    }

    public int getStudentCount() {
        return getStudentCount;

    }

    public int getLecturerCount() {
        return lecturerCount;
        
    }
    
    public int getCourseCount() {
        return courseCount;
        
    }

    public int getEnrolmentCount() {
        return enrolmentCount;
    }
}