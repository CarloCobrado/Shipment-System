public class StandardShipment extends Shipment {
    private double insuranceFee;

    public StandardShipment(String trackingNumber, String sender, String receiver,
                            double weight, double baseRate, double distanceKm, double insuranceFee) {
        super(trackingNumber, sender, receiver, weight, baseRate, distanceKm);
        this.insuranceFee = insuranceFee;
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() + insuranceFee;
    }

    @Override
    double getAverageDistancePerDay() {
        return 500.0;
    }

    @Override
    int getExtraDays() {
        return 0;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + String.format("Insurance Fee: $%.2f\n", insuranceFee);
    }
}