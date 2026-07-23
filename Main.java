public class Main {
    public static void main(String[] args) {
        Radar radar = new Radar();
        radar.addRule(new Speed("Truck", 60, 300));
        radar.addRule(new Speed("Private", 80, 300));
        radar.addRule(new Seatbelt());

        Observation obs1 = new Observation("KXF345", "2025-01-01", "Private", 94, false);
        Observation obs2 = new Observation("GTI3854", "2025-01-01", "Truck", 55, true);
        Observation obs3 = new Observation("TBV6564", "2025-01-01", "Truck", 75, false);

        Fine f1 = radar.processObservation(obs1);
        if (f1 != null) f1.print();

        Fine f2 = radar.processObservation(obs2);
        if (f2 != null) f2.print();

        Fine f3 = radar.processObservation(obs3);
        if (f3 != null) f3.print();

        radar.printFines();
        radar.printViolations();
    }
}