public class Speed implements Rule {
    private final String carType;
    private final double maxSpeed;
    private final double fee;

    public Speed(String carType, double maxSpeed, double fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Violation check(Observation obs) {
        if (obs.getCarType().equalsIgnoreCase(carType) && obs.getSpeed() > maxSpeed) {
            String desc = "Speed of " + (int) obs.getSpeed() +
                    " exceeded max allowed " + (int) maxSpeed + " ";
            return new Violation("Speed", desc, fee);
        }
        return null;
    }
}