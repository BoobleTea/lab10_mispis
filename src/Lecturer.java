public class Lecturer extends Researcher {
    private final String academicTitle;

    public Lecturer(int id, String fullName, String researchArea, String academicTitle) {
        super(id, fullName, researchArea);
        this.academicTitle = academicTitle;
    }

    public String getAcademicTitle() { return academicTitle; }
}
