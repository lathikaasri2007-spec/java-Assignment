package flightbooking;

abstract class Segment {
	protected String id;
    protected String city;
    protected double cost;

	public Segment(String id, String city, double cost) {
		
		// TODO Auto-generated constructor stub
		this.id = id;
        this.city = city;
        this.cost = cost;
	}
	public String getId() { return id; }
    public String getCity() { return city; }
    public double getCost() { return cost; }

    public void setCost(double cost) { this.cost = cost; }

    // Abstract method (Polymorphism)
    public abstract double estimateCost();
    public abstract String getDetails();

}
