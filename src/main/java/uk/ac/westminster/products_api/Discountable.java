package uk.ac.westminster.products_api;

public interface Discountable {
    void applyDiscount(Double rate);
    double getDiscountedPrice();
}
