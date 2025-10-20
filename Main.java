import java.time.Year;

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2013, "Black", 1750000, "B777OP154"),
            new Car(2, "Honda", "Civic", 2019, "White", 1890000, "X777XX154"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 5050000, "A777AA154"),
            new Car(4, "BMW", "X5", 2018, "Blue", 2450000 "X777AM154"),
            new Car(5, "Toyota", "RAV4", 2015, "Silver", 4500000, "X777EP154")
        };
        
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Машины марки Toyota:");
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " (" + car.getYear() + ")");
        }
        
        System.out.println("\nМашины Toyota старше 3 лет:");
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 3);
        for (Car car : oldToyotaCars) {
            int yearsOld = Year.now().getValue() - car.getYear();
            System.out.println(car.getBrand() + " " + car.getModel() + " (" + car.getYear() + ", " + yearsOld + " лет)");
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
    
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = Year.now().getValue();
        
        int count = 0;
        for (Car car : cars) {
            int yearsOperational = currentYear - car.getYear();
            if (car.getBrand().equalsIgnoreCase(brend) && yearsOperational > years) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            int yearsOperational = currentYear - car.getYear();
            if (car.getBrand().equalsIgnoreCase(brend) && yearsOperational > years) {
                result[index] = car;
                index++;
            }
        }
        
        return result;
    }
}