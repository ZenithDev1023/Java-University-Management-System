class Enrolment {
    // Instance variables
    private String enrolmentId;
    private Student student;
    private Course course;
    private EnrolmentStatus status;
    private String grade;

    // Enum
    public enum EnrolmentStatus {
        ACTIVE,
        DROPPED,
        COMPLETED
    }

    // No argument Constructor
    public Enrolment() {
        this.enrolmentId = "UNASSIGNED";
        this.student = null;
        this.course = null;
        this.enum = EnrolmentStatus.ACTIVE;
        this.grade = "UNASSIGNED";
    }

    public Enrolment(String enrolmentId, Student student, Course course) {
        this();
        this.enrolmentId = enrolmentId;
        this.student = student;
        this.course = course;
    }


    // Behaviour methods
    public boolean drop(String enrolmentId, EnrolmentStatus enum) {
        if (status == EnrolmentStatus.DROPPED) {
            System.out.println("Enrolment is already dropped");
            return false;
        }

        if (status == EnrolmentStatus.COMPLETED) {
            System.out.println("Cannot drop a completed enrolment");
            return false;
        }

        status = EnrolmentStatus.DROPPED;
        return true;
    }

    public boolean complete(String grade) {
        if (status == EnrolmentStatus.COMPLETED) {
            System.out.println("Enrolment already completed");
            return false;
        }

        if (grade == null || grade.isEmpty()) {
            throw new IllegalArgumentException("Grade cannot be null or empty");
        }

        this.grade = grade;
        status = EnrolmentStatus.COMPLETED;
        return true;
    }


    // Getters
    public String getEnrolmentId() {
        return enrolmentId;
    }

    public Student getStudent() {
        return student;
    }
    
    public Course getCourse() {
        return course;
    }

    public EnrolmentStatus getStatus() {
        return status;
    }

    public String getGrade() {
        return grade;
    }
}