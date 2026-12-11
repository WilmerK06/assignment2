public class CarFactory {
    static public Car createCar(String type) {
        return switch (type) {
            case "Volvo240" -> new Volvo240();
            case "Saab95" -> new Saab95();
            default -> throw new IllegalStateException("Unexcpected value: " + type);
        };
    }
}
