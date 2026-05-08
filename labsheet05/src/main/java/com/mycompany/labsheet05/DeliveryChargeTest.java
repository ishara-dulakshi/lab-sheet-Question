public class DeliveryChargeTest {

    public static void main(String[] args) {

        DeliveryChargeCalculator calculator =
                new DeliveryChargeCalculator();

        double charge1 = calculator.calculateCharge(1000);

        double charge2 = calculator.calculateCharge(1000, 5);

        double charge3 =
                calculator.calculateCharge(1000, 5, 10);

        double charge4 =
                calculator.calculateCharge(1000, true);

        System.out.println("Base Charge : " + charge1);

        System.out.println("Base + Distance Charge : "
                + charge2);

        System.out.println("Base + Distance + Weight Charge : "
                + charge3);

        System.out.println("Express Delivery Charge : "
                + charge4);
    }
}
// This is compile-time polymorphism because Java chooses
// the correct overloaded method during compilation.