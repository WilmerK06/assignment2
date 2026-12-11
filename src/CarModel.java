import java.util.ArrayList;

public class CarModel {
    ArrayList<Car> cars = new ArrayList<>();
    ArrayList<UpdateObserver> observers = new ArrayList<>();

    public void addObserver(UpdateObserver observer){
        observers.add(observer);
    }
    private void notifyObservers(){
        for(UpdateObserver observer : observers){
            observer.onUpdated();
        }
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addRandomCar() {
        if (cars.size() < 10) {
            int randomNum = (int) (Math.random() * 2);
            String carString = switch (randomNum) {
                case 0 -> "Saab95";
                case 1 -> "Volvo240";
                default -> throw new IllegalStateException("Unexcpected value: " + randomNum);
            };
            Car car = CarFactory.createCar(carString);
            cars.add(car);
        }
    }
    public void removeLastCar() {
        if (!cars.isEmpty()) {
            cars.removeLast();
        }
    }

    public void updateWorld(){
        for (Car car : cars) {
            car.move();
        }

        for (Car car : cars) {
            boolean isOutofBoundsPosX = car.getPoint().getX() > 700;
            boolean isOutofBoundsNegX = car.getPoint().getX() < 0;

            boolean isOutofBoundsPosY = car.getPoint().getY() > 500;
            boolean isOutofBoundsNegY = car.getPoint().getY() < 0;

            if (isOutofBoundsPosX | isOutofBoundsNegX | isOutofBoundsPosY | isOutofBoundsNegY) {
                car.turnLeft();
                car.turnLeft();
            }
        }
        notifyObservers();
    }
    void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }

    }
    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }
    void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    void brake(double amount) {
        for(Car car : cars) {
            car.brake(amount);
        }
    }
    void stopAllCars(){
        for(Car car : cars){
            car.stopEngine();
        }
    }
    void startAllCars(){
        for (Car car : cars){
            car.startEngine();
        }
    }
    void turboOn(){
        for (Car car : cars){
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOn();
            }
        }
    }
    void turboOff(){
        for (Car car : cars){
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOff();
            }
        }
    }

}
