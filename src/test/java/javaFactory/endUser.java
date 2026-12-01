package javaFactory;

public class endUser {
    public static void main(String[] args) {
        Car car = null;
        car = getCar("Honda");
        car.viewCar();
        car.driveCar();

        car = getCar("Huyndai");
        car.viewCar();
        car.driveCar();

        car = getCar("Toyota");
        car.viewCar();
        car.driveCar();
    }

    public static Car getCar(String carName) {
        Car car = null;

        switch (carName) {
            case "Honda":
                car = new Honda();
                break;
            case "Toyota":
                car = new Toyota();
                break;
            case "Huyndai":
                car = new Huyndai();
                break;
            default:
                throw new RuntimeException("Car name is not exist!!");
        }

        return car;
    }

}
