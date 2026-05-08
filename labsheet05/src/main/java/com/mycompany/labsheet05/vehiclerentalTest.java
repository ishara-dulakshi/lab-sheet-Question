public class vehiclerentalTest {

    public static void main(String[] args) {

        Vehicle vehicle1 =
                new Car("CAR101", "Toyota", 5, 8000);

        Vehicle vehicle2 =
                new Bike("BIKE201", "Honda", 10, 500);

        System.out.println("=== Car Details ===");

        vehicle1.displayVehicleInfo();

        System.out.println("Rental Cost : "
                + vehicle1.calculateRentalCost());

        System.out.println("\n=== Bike Details ===");

        vehicle2.displayVehicleInfo();

        System.out.println("Rental Cost : "
                + vehicle2.calculateRentalCost());
    }
}

// This is runtime polymorphism because Java decides
// which overridden method to run based on the actual object type.