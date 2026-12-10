import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in an appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    public ArrayList<Car> getCars() {
        return cars;
    }
    public void addCar(Car car) {
        cars.add(car);
    }

    public void addRandomCar() {
        if (cars.size() < 10) {
            int randomNum = (int) (Math.random() * 2);
            Car car = switch (randomNum) {
                case 0 -> new Saab95();
                case 1 -> new Volvo240();
                default -> throw new IllegalStateException("Unexcpected value: " + randomNum);
            };
            cars.add(car);
        }
    }
    public void removeLastCar() {
        if (!cars.isEmpty()) {
            cars.removeLast();
        }
    }

    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;
    // TODO A list of cars, modify if needed
    ArrayList<Car> cars = new ArrayList<>();

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            for (Car car : cars) {
                car.move();
                // repaint() calls the paintComponent method of the panel
                //frame.drawPanel.moveit(
                        //(int) cars.get(0).getPoint().getX(),
                        //(int) cars.get(0).getPoint().getY(),
                        //(int) cars.get(1).getPoint().getX(),
                        //(int) cars.get(1).getPoint().getY());
                frame.drawPanel.revalidate();
                frame.drawPanel.repaint();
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
        }
    }

    void gas(int amount) {

        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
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

    void brake(int amount) {
        double brake = (amount / 100.0);
        for(Car car : cars) {
            car.brake(brake);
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
