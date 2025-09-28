public abstract class Shipment {

    private String trackingNumber;
    private String sender;
    private String receiver;
    private double weight;
    private double baseRate;
    private double distanceKm;
    private boolean delivered;

    public Shipment(String trackingNumber, String sender, String receiver,
                    double weight, double baseRate, double distanceKm) {
        this.trackingNumber = trackingNumber;
        this.sender = sender;
        this.receiver = receiver;
        setWeight(weight);
        setBaseRate(baseRate);
        setDistanceKm(distanceKm);
        this.delivered = false;
    }

    public double calculateCost() {
        return weight * baseRate;
    }

    public void markDelivered() {
        delivered = true;
    }

    public String getDeliveryStatus() {
        return delivered ? "Delivered" : "In Transit";
    }

        public int getEstimatedDeliveryDays() {
        return (int) Math.ceil(distanceKm / getAverageDistancePerDay()) + getExtraDays();
    }

    abstract double getAverageDistancePerDay();
    abstract int getExtraDays();

    public String getDetails() {
        return String.format(
            "Tracking: %s\nSender: %s\nReceiver: %s\nWeight: %.2f kg\nBase Cost: $%.2f\nStatus: %s\nEstimated Delivery: %d days\n",
            trackingNumber, sender, receiver, weight, calculateCost(),
            getDeliveryStatus(), getEstimatedDeliveryDays()
        );
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public double getWeight() {
        return weight;
    
    }

    public void setWeight(double weight) {
        if (weight <= 0) throw new IllegalArgumentException("Weight must be positive.");
        this.weight = weight;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public void setBaseRate(double baseRate) {
        if (baseRate <= 0) throw new IllegalArgumentException("Base rate must be positive.");
        this.baseRate = baseRate;
    }

    public double getDistanceKm() {
        return distanceKm;
    }
    
    public void setDistanceKm(double distanceKm) {
        if (distanceKm <= 0) throw new IllegalArgumentException("Distance must be positive.");
        this.distanceKm = distanceKm;
    }
}