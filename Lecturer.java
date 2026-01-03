class Lecturer {
    private String lecturerId;
    private String name;
    private String department;
    private Course[] coursesTaught;
    private int courseCount;

    // Constants
    private static final int MAX_COURSES = 10;

    // No-argument Constructor
    public Lecturer() {
        this.lecturerId = "UNASSIGNED";
        this.name = "UNASSIGNED";
        this.department = "UNASSIGNED";
        this.coursesTaught = new Course[MAX_COURSES];
        this.courseCount = 0;
    }

    // Overloaded Constructor
    public Lecturer(String lecturerId, String name String department) {
        this();
        this.lecturerId = lecturerId;
        this.name = name;
        this.department = department;
    }


    // Behaviour methods
    public boolean assignCourse(Course c) {
        if (c == null || c.getCourseId() == null || c.getCourseId().isEmpty()) {
            throw new IllegalArgumentException("Course or Course ID cannot be null or empty");
        }

        if (courseCount >= coursesTaught.length) {
            System.out.println("Max capacity of enrolments on course reached!");
            return false;
        }

        for (int i = 0; i < courseCount; i++) {
            if (coursesTaught[i].getCourseId().equals(c.getCourseId())) {
                System.out.println("Lecturer is already assigned to this course!");
                return false;
            }
        }


        coursesTaught[courseCount] = c;
        coursesCount++;

        return true;
    }


    public boolean removeCourse(String courseId) {
        if (courseId == null || courseId.isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be null or empty");
        }

        if (courseCount == 0) {
            System.out.println("No current assigned courses");
            return false;
        }

        int index = -1

        for (int i = 0; i < courseCount; i++) {
            if (courseTaught[i].getCourseId().equals(courseId)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Cannot find the course with that ID");
            return false;
        }

        for (int i = index; i < courseCount - 1; i++) {
            coursesTaught[i] = coursesTaught[i + 1];
        }

        coursesTaught[courseCount - 1] = null;
        courseCount--;

        return true;
    }


    public String getTeachingLoad() {
        if (coursesCount == 0) {
            return "No current enrollments";
        }

        StringBuilder transcript = new StringBuilder();

        for (int i = 0; i < enrolmentCount; i++) {
            Course c = coursesTaught[i];

            transcript.append("Course ID: ")
                      .append(c.getCourse().getCourseId())
                      .append("\n");

            transcript.append("Course Name: ")
                      .append(c.getCourse().getCourseName())
                      .append("\n");

            transcript.append("Enroll Count: ")
                      .append(c.getCourse().enrolmentCount())
                      .append("\n");

            transcript.append("\n");
        }

        return transcript.toString();
    }


    // Getters
    public String getLecturerId() {
        return lecturerId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getCourseCount() {
        return courseCount;
    }
}