import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Radar {
    private final List<Rule> rules = new ArrayList<>();
    private final List<Fine> fineHistory = new ArrayList<>();
    private final Map<String, Integer> violationStats = new HashMap<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public Fine processObservation(Observation obs) {
        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {
            Violation v = rule.check(obs);
            if (v != null) {
                violations.add(v);
                violationStats.merge(v.getType(), 1, Integer::sum);
            }
        }

        if (violations.isEmpty()) {
            return null;
        }

        Fine fine = new Fine(obs.getPlateNumber(), violations);
        fineHistory.add(fine);
        return fine;
    }

    public void printFines() {
        System.out.println("All Fines:");
        for (Fine f : fineHistory) {
            System.out.println(f.getPlateNumber() + " -> " + (int) f.getTotalAmount() + " EGP");
        }
    }

    public void printViolations() {
        System.out.println("All Violations:");
        for (Map.Entry<String, Integer> entry : violationStats.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " violations");
        }
    }
}