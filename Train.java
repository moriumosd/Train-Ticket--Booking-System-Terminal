public class Train {

    private String route;
    private String trainName;
    private String departureTime;
    private String arrivalTime;
    private double price;
    private int seats;

    public Train(String route,
                 String trainName,
                 String departureTime,
                 String arrivalTime,
                 double price,
                 int seats) {

        this.route = route;
        this.trainName = trainName;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.seats = seats;
    }

    public String getRoute() {
        return route;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public double getPrice() {
        return price;
    }

    public int getSeats() {
        return seats;
    }

    public void reduceSeats(int qty) {
        seats -= qty;
    }
}