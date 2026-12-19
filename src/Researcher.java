public class Researcher extends Employee {
    private final String researchArea;

    public Researcher(int id, String fullName, String researchArea) {
        super(id, fullName);
        this.researchArea = researchArea;
    }

    public String getResearchArea() { return researchArea; }
}
