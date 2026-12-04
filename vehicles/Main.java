
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vehicle [] arr = new Vehicle[4];
		arr[0] = new Car ("10101", 100.0, 3);
		arr[1] = new Car ("20202", 200.0, 2);
		arr[2] = new Truck ("30303", 80.0, 4);
		arr[3] = new Car ("40404", 50.0, 8);
		
		double maxPrice = arr[0].getPrice();
		int maxVehicle = 0;
		
		for (int i=0; i<4;  i++)
		{
			if (arr[i].getPrice()>maxPrice)
			{
				maxPrice = arr[i].getPrice();
				maxVehicle = i;
			}
		}
		
		System.out.println("Vehicle that has highest price= " + arr[maxVehicle].getNumberPlate());
	}

}
