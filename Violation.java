public class Violation {
    private final String type;
    private final String description;
    private final double fee;

    public Violation(String type, String description, double fee) {
        this.type = type;
        this.description = description;
        this.fee = fee;
    }

    public String getType() { return type; }
    public String getDescription() { return description; }
    public double getFee() { return fee; }
}