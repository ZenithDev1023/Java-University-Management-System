class Student {
    // Instance variables
    private String studentId;
    private String name;
    private int age;
    private String degreeProgram;
    private Enrolment[] enrolments;
    private int enrolmentCount;

    // Constants
    private static final int MAX_ENROLMENTS = 10;

    // No-argument Constructor
    public Student() {
        this.studentId = "UNASSIGNED";
        this.name = "UNKNOWN";
        this.age = 0;
        this.degreeProgram = "UNASSIGNED";
        this.enrolments = new Enrolment[MAX_ENROLMENTS];
        this.enrolmentCount = 0;
    }

    // Overloaded Constructor
    public Student(String studentId, String name, int age) {
        this();
        this.studentId = studentId;
        this.name = name;
        this.age = age;
    }


    // Behaviour methods
    public boolean enrolInCourse(Course c) {
        if (c == null || c.getCourseId() == null || c.getCourseId().isEmpty()) {
            throw new IllegalArgumentException("Course or course ID cannot be null or empty!");
        }

        if (enrolmentCount >= enrolments.length) {
            System.out.println("Student enrolment limit reached");
            return false;
        }

        for (int i = 0; i < enrolmentCount; i++) {
            if (enrolments[i].getCourseId().equals(c.getCourseId())) {
                System.out.println("Student already enrolled in this course");
                return false;
            }
        } 

        String enrolmentId = "E" + (enrolmentCount + 1);
        enrolments[enrolmentCount] = new Enrolment(enrolmentId, this, c);
        enrolmentCount++;

        return true;
    }


    public boolean dropCourse(String courseId) {
        if (courseId == null || courseId.isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be null or empty");
        }

        if (enrolmentCount == 0) {
            System.out.println("Student isn't enrolled in any courses");
            return false;
        }

        int index = -1;

        for (int i = 0; i < enrolmentCount; i++) {
            if (enrolments[i].getCourseId().equals(courseId)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Cannot find the course with that ID");
            return false;
        }

        for (int i = index; i < enrolmentCount - 1; i++) {
            enrolments[i] = enrolments[i + 1];
        }


        enrolments[enrolmentCount - 1] = null;
        enrolmentCount--;

        return true;
    }


    public boolean isEnrolledIn(String courseId) {
        if (courseId == null || courseId.isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be null or empty");
        }

        for (int i = 0; i < enrolmentCount; i++) {
            if (enrolments[i].getCourseId().equals(courseId)) {
                return true;
            }
        }

        return false;
    }


    public String getTranscript() {
        if (enrolmentCount == 0) {
            return "No courses on transcript.";
        }

        StringBuilder transcript = new StringBuilder();

        for (int i = 0; i < enrolmentCount; i++) {
            Enrolment e = enrolments[i];

            transcript.append("Course ID: ")
                      .append(e.getCourse().getCourseId())
                      .append("\n");

            transcript.append("Course Name: ")
                      .append(e.getCourse().getCourseName())
                      .append("\n");

            transcript.append("Status: ")
                      .append(e.getStatus())
                      .append("\n");

            if (e.getStatus() == EnrolmentStatus.COMPLETED) {
                transcript.append("Grade: ")
                          .append(e.getGrade())
                          .append("\n");
            }

            transcript.append("\n");
        }

        return transcript.toString();
    }


    // Getters
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getEnrolmentCount() {
        return enrolmentCount;
    }
}