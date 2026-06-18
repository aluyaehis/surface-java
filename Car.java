public class Car {
    String brand;
    String color;
    int speed;

    public void displayDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println(" Current Speed: " + speed + "km/h");
    }

    public void accelerate(int increaseAmount) {
        speed += increaseAmount;
        System.out.println(brand + " accelerated! New speed is " + speed + " km/h");
    }
}
