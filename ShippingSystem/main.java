public class main {
    public static void main(String[] args) {
        // Create Standard Shipment
        StandardShipment standard = new StandardShipment(
            "STD123", "Alice", "Bob",
            10.0, 5.0, 1200.0, 50.0
        );

        // Create Express Shipment
        ExpressShipment express = new ExpressShipment(
            "EXP456", "Charlie", "Diana",
            5.0, 8.0, 1600.0, "High"
        );

        // Create International Shipment
        InternationalShipment international = new InternationalShipment(
            "INT789", "Eve", "Frank",
            3.5, 6.0, 2400.0, 100.0, "Germany"
        );

        // Print details
        System.out.println("=== Standard Shipment ===");
        System.out.println(standard.getDetails());

        System.out.println("=== Express Shipment ===");
        System.out.println(express.getDetails());
        System.out.println("High Priority? " + express.isHighPriority());

        System.out.println("=== International Shipment ===");
        System.out.println(international.getDetails());
        System.out.println("Requires Customs Declaration? " + international.requiresCustomsDeclaration());
    }
}
