public class Main
{
	public static void main(String[] args) {
		DelimiterMatching test1 = new DelimiterMatching ();
		System.out.println("{(a+b)*(c+d)} == " + test1.isDelimiterMatching ("{(a+b)*(c+d)}"));
		System.out.println();
		
		DelimiterMatching test2 = new DelimiterMatching ();
		System.out.println("{(a+b)+[x*(c+d)]} == " + test1.isDelimiterMatching ("{(a+b)+[x*(c+d)]}"));
		System.out.println();
		
		DelimiterMatching test3 = new DelimiterMatching ();
		System.out.println("{(a+b)+[x*(c+d)}} == " + test1.isDelimiterMatching ("{(a+b)+[x*(c+d)}}"));
		System.out.println();
	}
}
