public class Person {
    private String name;
    private  Car car;

    public Person(String name, Car car) {
        this.name = name;
        this.car = car;
    }

    public Person(String name) {
        this.name = name;
    }


    public String getName() {
        return this.name;
    }

    public Car getCar() {
        return this.car;
    }

    @Override
    public String toString() {
        return this.name + " " + this.car;
    }


    public static Car[] getCars(Person[] persons) {
        int numOfCars = 0;
        for(int i = 0; i < persons.length; i++) {
            if(persons[i].getCar() != null) {
                numOfCars++;
            }
        }

        Car[] cars = new Car[numOfCars];
        int count = 0;
        for(int i = 0; i < persons.length; i++) {
            if(persons[i].getCar() != null) {
                cars[count] = persons[i].getCar();
                count++;
            }
        }

        return cars;
    }

    public static Car[] expensiveCars(Person[] persons, int minPrice) {
        int numOfCars = 0;
        for(int i = 0; i < persons.length; i++) {
            if(persons[i].getCar() != null && persons[i].getCar().getPrice() > minPrice) {
                numOfCars++;
            }
        }
        Car[] cars = new Car[numOfCars];
        int count = 0;
        for(int i = 0; i < persons.length; i++) {
            if(persons[i].getCar() != null && persons[i].getCar().getPrice() > minPrice) {
                cars[count] = persons[i].getCar();
                count++;
            }
        }

        return cars;
    }

    public static int getPrice(Person[] persons, String name) {
        int carPrice = 0;
        for(int i = 0; i < persons.length; i++) {
            if(persons[i].name == name) {
                carPrice = persons[i].getCar().getPrice();
            }
        }

        return carPrice;
    }
}
