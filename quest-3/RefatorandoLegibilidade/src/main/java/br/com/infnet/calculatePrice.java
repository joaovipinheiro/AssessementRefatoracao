public double calculatePrice(double basePrice, int customerType, boolean holiday) {
    double customerDiscount = getCustomerDiscount(customerType);
    double holidayDiscount = holiday ? 0.05 : 0.0;

    double totalDiscount = customerDiscount + holidayDiscount;

    return applyDiscount(basePrice, totalDiscount);
}

private double getCustomerDiscount(int customerType) {
    return switch (customerType) {
        case 1 -> 0.10;
        case 2 -> 0.15;
        default -> 0.0;
    };
}

private double applyDiscount(double price, double discount) {
    return price * (1 - discount);
}

// Somente para o código parar de dar erro
public void main() {
}
