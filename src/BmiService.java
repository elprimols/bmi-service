public class BmiService {
    public int calculate(double heightInMeters, double weightInKilograms) {
        double index = weightInKilograms / (heightInMeters * heightInMeters);
        return (int) index;
    }
}