public class Car {
    private String make;
    private int price;

    public Car(String make, int price) {
        this.make = make;
        this.price = price;
    }

    public String getMake() {
        return this.make;
    }

    public int getPrice() {
        return this.price;
    }

    @Override
    public String toString() {
        return this.make + "(" + this.price + ")";
    }
}
