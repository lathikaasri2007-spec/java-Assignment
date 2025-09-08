package flightbooking;

public class TravelAppMain {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Itinerary itin = new Itinerary("IT2025", "Alice",
                java.time.LocalDate.of(2025, 9, 10),
                java.time.LocalDate.of(2025, 9, 20));

        // Add flight (using overloading)
        itin.addFlight("F101", "AI202", "Delhi","Paris",
                java.time.LocalDateTime.of(2025, 9, 10, 10, 30),
                java.time.LocalDateTime.of(2025, 9, 10, 18, 45), 550);

        // Add hotel
        itin.addHotel(new HostelBooking("H201", "Eiffel Hotel", "Paris",
                java.time.LocalDate.of(2025, 9, 10),
                java.time.LocalDate.of(2025, 9, 15), 120));

        // Add another flight
        itin.addFlight(new FlightSegment("F102", "AF301", "Paris", "Rome",
                java.time.LocalDateTime.of(2025, 9, 15, 9, 0),
                java.time.LocalDateTime.of(2025, 9, 15, 11, 0), 200));

        // Add hotel in Rome
        itin.addHotel(new HostelBooking("H301", "Colosseum Inn", "Rome",
                java.time.LocalDate.of(2025, 9, 15),
                java.time.LocalDate.of(2025, 9, 20), 100));

        // Print schedule
        itin.printDayWiseSchedule();

        // Optimize and suggest best value
        TravelService.optimizeCost(itin);
        TravelService.printBestValue(itin);

	}

}
