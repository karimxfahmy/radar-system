public class Seatbelt implements Rule {
    private static final double FEE = 100;

    @Override
    public Violation check(Observation obs) {
        if (!obs.isSeatbeltFastened()) {
            return new Violation("Seatbelt", "Seatbelt not fastened", FEE);
        }
        return null;
    }
}