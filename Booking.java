public class Booking extends BaseBooking {

    @Override
    public double calculateCost(double price, int qty) {

        double total = super.calculateCost(price, qty);

        if (qty >= 5) {
            total = total - (total * 0.10);
        }

        return total;
    }

    public double calculateCost(double price) {
        return price;
    }
}