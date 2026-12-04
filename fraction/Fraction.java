public class Fraction {
	private int numerator;
	private int denominator;
	
	Fraction ()
	{
		numerator= -1;
		denominator= -1;
	}
	
	Fraction (int numerator, int denominator)
	{
		this.numerator = numerator;
		this.denominator = denominator;
	}
	
	Fraction (Fraction fraction)
	{
		numerator = fraction.numerator;
		denominator = fraction.denominator;
	}

	public int getNumerator() {
		return numerator;
	}

	public void setNumerator(int numerator) {
		this.numerator = numerator;
	}

	public int getDenominator() {
		return denominator;
	}

	public void setDenominator(int denominator) {
		this.denominator = denominator;
	}
	
	public void add (Fraction fraction)
	{
		numerator = this.numerator*fraction.denominator + fraction.numerator*this.denominator;
		denominator = this.denominator*fraction.denominator;
	}
	
	public String toString ()
	{
		return ("fraction = " +numerator+ "/" +denominator);
	}
}
