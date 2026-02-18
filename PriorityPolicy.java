public class PriorityPolicy {

    public int score(Household h) {
        int score = h.getMembersCount(); 

        if (h.hasInfant()) {
            score += 3;
        }
        if (h.hasElderly()) {
            score += 2;
        }
        if (h.hasMedical()) {
            score += 4;
        }

        return score;
    }
}
