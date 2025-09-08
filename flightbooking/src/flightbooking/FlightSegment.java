package flightbooking;

public class FlightSegment extends Segment {
	private String flightNo;
    private String origin;
    private String destination;
    private java.time.LocalDateTime depart;
    private java.time.LocalDateTime arrive;

    public FlightSegment(String id, String flightNo, String origin, String destination,
                         java.time.LocalDateTime depart, java.time.LocalDateTime arrive, double fare) {
        super(id, origin, fare);
        this.flightNo = flightNo;
        this.origin = origin;
        this.destination = destination;
        this.depart = depart;
        this.arrive = arrive;
    }

    // Overridden
    @Override
    public double estimateCost() {
        return cost; // cost = fare
    }

    @Override
    public String getDetails() {
        return "Flight " + flightNo + " from " + origin + " to " + destination +
               " | Depart: " + depart + " | Arrive: " + arrive +
               " | Fare: $" + cost;
    }

	
}
