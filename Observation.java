public class Observation {
    private final String plateNumber;
    private final String date;
    private final String carType;
    private final double speed;
    private final boolean seatbeltStatus;

    public Observation(String plateNumber, String date, String carType,
                       double speed, boolean seatbeltStatus) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltStatus = seatbeltStatus;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getDate() { return date; }
    public String getCarType() { return carType; }
    public double getSpeed() { return speed; }
    public boolean isSeatbeltFastened() { return seatbeltStatus; }
}