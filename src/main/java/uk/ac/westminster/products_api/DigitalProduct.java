
package uk.ac.westminster.products_api;

public class DigitalProduct extends Product implements Discountable {

    private String downloadUrl;
    private double fileSizeMB;
    private double discountRate = 0.0;

    // Constructor
    public DigitalProduct() {
        super();
    }

    public DigitalProduct(Long id,
                          String name,
                          double prize,
                          String downloadUrl,
                          double fileSizeMB) {
        super(id, name, prize);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    // Getters
    public String getDownloadUrl() {
        return downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }

    // Setters
    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }



    @Override
    public void applyDiscount(Double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 20%"
            );
        }

        this.discountRate = rate;
    }

    // Get discounted price
    @Override
    public double getDiscountedPrice() {
        return getPrice() * (1 - discountRate);
    }

    // Product summary
    @Override
    public String getSummary() {
        return "Digital: " + getName() + "| Download - " + downloadUrl;
    }
}
