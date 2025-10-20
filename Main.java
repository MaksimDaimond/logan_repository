public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2013, "Black", 1750000, "B777OP154"),
            new Car(2, "Honda", "Civic", 2017, "White", 2000000, "E777KX154"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 2500000, "X777AM154"),
            new Car(4, "BMW", "X5", 2018, "Blue", 3000000, "A777AA154")
        };
        
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Машины марки Toyota:");
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel());
        }
    }
    
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                result[index] = car;
                index++;
            }
        }
        
        return result;
    }
}