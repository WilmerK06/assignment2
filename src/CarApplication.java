void main() {
    // Instance of this class
    CarModel model = new CarModel();

    Volvo240 volvo = new Volvo240();
    Saab95 saab = new Saab95();

    volvo.position.setLocation(0, 0);
    saab.position.setLocation(100, 0);

    model.addCar(volvo);
    model.addCar(saab);
    // Start a new view and send a reference to the controller
    CarController cc = new CarController(model);
    new CarView("CarSim 1.0", cc, model);
    cc.startTimer();
}