public class InternationalShipment extends Shipment {
    private double customsFee;
    private String destinationCountry;

    public InternationalShipment(String trackingNumber, String sender, String receiver,
                                 double weight, double baseRate, double distanceKm,
                                 double customsFee, String destinationCountry) {
        super(trackingNumber, sender, receiver, weight, baseRate, distanceKm);
        this.customsFee = customsFee;
        this.destinationCountry = destinationCountry;
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() + customsFee;
    }

    @Override
    protected double getAverageDistancePerDay() { return 400.0; }

    @Override
    protected int getExtraDays() { return 2; }

    public boolean requiresCustomsDeclaration() {
        return getWeight() > 2.0;
    }

    @Override
    public String getDetails() {
        return super.getDetails() +
               String.format("Customs Fee: $%.2f\nDestination: %s\n", customsFee, destinationCountry);
    }
}