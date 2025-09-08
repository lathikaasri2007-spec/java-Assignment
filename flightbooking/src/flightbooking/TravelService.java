package flightbooking;

public class TravelService {

	 public static void searchFlights() {
	        System.out.println("Searching flights... (stub)");
	    }

	    public static void searchHotels() {
	        System.out.println("Searching hotels... (stub)");
	    }

	    public static void optimizeCost(Itinerary itin) {
	        System.out.println("Optimizing costs for itinerary. Current total = $" + itin.getTotalCost());
	    }

	    public static void printBestValue(Itinerary itin) {
	        java.util.Map<String, Double> cityBudget = itin.getCityWiseBudget();
	        String bestCity = java.util.Collections.min(cityBudget.entrySet(),
	                java.util.Map.Entry.comparingByValue()).getKey();
	        System.out.println("Best value city (lowest spend): " + bestCity +
	                " ($" + cityBudget.get(bestCity) + ")");
	    }

}
