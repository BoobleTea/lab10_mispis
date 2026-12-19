public class Course {
    private final String title;
    private Lecturer lecturer;

    public Course(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public Lecturer getLecturer() { return lecturer; }

    public void assignLecturer(Lecturer lecturer) {
        if (lecturer == null) throw new IllegalArgumentException("Не выбран преподаватель");
        this.lecturer = lecturer;
    }
}
