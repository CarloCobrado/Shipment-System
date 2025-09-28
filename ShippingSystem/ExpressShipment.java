public class ExpressShipment extends Shipment {
    private String priorityLevel;
    private double priorityFee;

    public ExpressShipment(String trackingNumber, String sender, String receiver,
                           double weight, double baseRate, double distanceKm, String priorityLevel) {
        super(trackingNumber, sender, receiver, weight, baseRate, distanceKm);
        setPriorityLevel(priorityLevel);
    }

    private void setPriorityLevel(String level) {
        if (level == null) throw new IllegalArgumentException("Priority level cannot be null.");

        switch (level) {
            case "Normal":
                this.priorityFee = 0;
                break;
            case "High":
                this.priorityFee = 200;
                break;
            case "Rush":
                this.priorityFee = 500;
                break;
            default:
                throw new IllegalArgumentException("Invalid priority level. Use Normal, High, or Rush.");
        }
        this.priorityLevel = level;
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() + priorityFee;
    }

    @Override
    protected double getAverageDistancePerDay() { return 800.0; }

    @Override
    protected int getExtraDays() { return 0; }

    public boolean isHighPriority() {
        return priorityLevel.equals("High") || priorityLevel.equals("Rush");
    }

    @Override
    public String getDetails() {
        return super.getDetails() + String.format("Priority Level: %s\nPriority Fee: $%.2f\n",
                                                  priorityLevel, priorityFee);
    }
}