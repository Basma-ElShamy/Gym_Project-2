public class ProteinShake implements Billable {
    private String flavor;
    private double price;

    public ProteinShake(String flavor, double price) {
        setFlavor(flavor);
        setPrice(price);
    }

    public String getFlavor() { return flavor; }
    public double getPrice() { return price; }

    public void setFlavor(String flavor) {
        if (flavor == null || flavor.trim().isEmpty()) {
            System.out.println("Refused: flavor can't be empty.");
        } else {
            this.flavor = flavor.trim();
        }
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Refused: price can't be negative.");
        } else {
            this.price = price;
        }
    }

    @Override
    public double calculateBill() { return price; }
}
