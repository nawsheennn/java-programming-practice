
public class Car extends Vehicle {
	private int numberOfPassengers;
	
	Car (String numberPlate, double price, int numberOfPassengers)
	{
		super (numberPlate, price);
		this.numberOfPassengers = numberOfPassengers;
	}

	public int getNumberOfPassengers() {
		return numberOfPassengers;
	}

	public double calculateFare (double distance)
	{
		return 20 + (numberOfPassengers*5) + distance*10;
	}

	@Override
	public String toString() {
		return super.toString() + "Car [numberOfPassengers=" + numberOfPassengers + "]";
	}

}
