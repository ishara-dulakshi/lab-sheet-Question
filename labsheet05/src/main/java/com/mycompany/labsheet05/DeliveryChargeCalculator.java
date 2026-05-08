class DeliveryChargeCalculator {

    // base charge only
    public double calculateCharge(double baseCharge) {
        return baseCharge;
    }

    // base charge + distance charge
    public double calculateCharge(double baseCharge, double distanceKm) {
        return baseCharge + (distanceKm * 100.0);
    }

    // base charge + distance + weight charge
    public double calculateCharge(double baseCharge,
                                  double distanceKm,
                                  double weightKg) {

        return baseCharge
                + (distanceKm * 100.0)
                + (weightKg * 50.0);
    }

    // express delivery
    public double calculateCharge(double baseCharge,
                                  boolean expressDelivery) {

        if (expressDelivery) {
            return baseCharge + 500.0;
        }

        return baseCharge;
    }
}