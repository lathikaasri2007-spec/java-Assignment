package flightbooking;

public class HostelBooking extends Segment {
	 private String hotelName;
	    private java.time.LocalDate checkIn;
	    private java.time.LocalDate checkOut;
	    private double nightlyRate;

	    public HostelBooking(String id, String hotelName, String city,java.time.LocalDate checkIn, java.time.LocalDate checkOut, double nightlyRate) {
	        super(id, city, nightlyRate);
	        this.hotelName = hotelName;
	        this.checkIn = checkIn;
	        this.checkOut = checkOut;
	        this.nightlyRate = nightlyRate;
	    }

	    public long getNights() {
	        return java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
	    }

	    // Overridden
	    @Override
	    public double estimateCost() {
	        return getNights() * nightlyRate;
	    }

	    @Override
	    public String getDetails() {
	        return "Hotel " + hotelName + " in " + city +
	               " | Check-in: " + checkIn + " | Check-out: " + checkOut +
	               " | Nights: " + getNights() + " | Cost: $" + estimateCost();
	    }

}
