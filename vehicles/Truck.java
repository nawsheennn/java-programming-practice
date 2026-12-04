
public class Truck extends Vehicle{
	private double weightCarriedInKG;
	
	Truck (String numberPlate, double price, double weightCarriedInKG)
	{
		super (numberPlate, price);
		this.weightCarriedInKG = weightCarriedInKG;
	}

	public double getWeightCarriedInKG() {
		return weightCarriedInKG;
	}

	public double calculateFare (double distance)
	{
		return 300 + (weightCarriedInKG*2) + distance*0.5;
	}

	@Override
	public String toString() {
		return super.toString() + "Truck [weightCarriedInKG=" + weightCarriedInKG + "]";
	}
	
}
