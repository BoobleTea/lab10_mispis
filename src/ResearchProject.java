import java.util.Arrays;

public class ResearchProject {
    private final String title;
    private Participation[] participants = new Participation[0];

    public ResearchProject(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }

    private boolean containsParticipant(Researcher researcher) {
        for (Participation participation : participants) {
            if (participation.getResearcher().getId() == researcher.getId()) {
                return true;
            }
        }
        return false;
    }

    public boolean addParticipant(Researcher researcher, int hours) {
        if (researcher == null || hours <= 0) return false;
        if (containsParticipant(researcher)) return false;
        participants = Arrays.copyOf(participants, participants.length + 1);
        participants[participants.length - 1] = new Participation(researcher, hours);
        return true;
    }

    public Participation[] getParticipants() {
        return participants.clone();
    }
}
