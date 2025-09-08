package flightbooking;

public class Itinerary {
	private String itinId;
    private String travelerName;
    private java.util.List<Segment> segments;
    private java.time.LocalDate startDate;
    private java.time.LocalDate endDate;

    public Itinerary(String itinId, String travelerName,
                     java.time.LocalDate startDate, java.time.LocalDate endDate) {
        this.itinId = itinId;
        this.travelerName = travelerName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.segments = new java.util.ArrayList<>();
    }

    // Method Overloading for adding flights
    public void addFlight(String id, String flightNo, String origin, String destination,
                          java.time.LocalDateTime depart, java.time.LocalDateTime arrive, double fare) {
        segments.add(new FlightSegment(id, flightNo, origin, destination, depart, arrive, fare));
    }

    public void addFlight(FlightSegment flight) {
        segments.add(flight);
    }

    public void addHotel(HostelBooking hotel) {
        segments.add(hotel);
    }

    public void removeSegment(String id) {
        segments.removeIf(s -> s.getId().equals(id));
    }

    // Encapsulation: only method to get cost
    public double getTotalCost() {
        double sum = 0;
        for (Segment s : segments) {
            sum += s.estimateCost();  
        }
        return sum;
    }

    public void printDayWiseSchedule() {
        System.out.println("\nItinerary for " + travelerName + " [" + itinId + "]");
        System.out.println("Travel Dates: " + startDate + " to " + endDate);
        System.out.println("------------------------------------------------");

        for (Segment s : segments) {
            System.out.println(s.getDetails()); 
        }

        System.out.println("------------------------------------------------");
        System.out.println("Total Cost: $" + getTotalCost());
    }

    public java.util.Map<String, Double> getCityWiseBudget() {
        java.util.Map<String, Double> budget = new java.util.HashMap<>();
        for (Segment s : segments) {
            budget.put(s.getCity(), budget.getOrDefault(s.getCity(), 0.0) + s.estimateCost());
        }
        return budget;
    }


}
