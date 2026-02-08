public class Main{
	// add method
	public static int add (int a, int b) {
		return a + b;
	}
	
	// multiply method
	public static int multiply(int a,int b) {
		return a * b;
	}
	
	// square method
	public static int square (int a) {
		return a * a;
	}
	
	public static void main (String[] args) {
		
		// Expression 1: (3 * 4 + 5 * 7) ^2
		int part1 = multiply(3, 4);
		int part2 = multiply(5, 7);
		int sum1 = add(part1, part2);
		
		int result1 = square(sum1);
		
		// Expression 2: (4 + 7) ^2 + (8 + 3)^2
		int sumA = add (4, 7);
		int squareA = square (sumA) ;
		
		int sumB = add (8, 3) ;
		int squareB = square(sumB) ;
		
		int result2 = add (squareA, squareB) ;
		
		// Output results
		System.out.println("Result of (3 * 4 + 5 * 7) ^2 = " + result1);
		System.out.println("Result of (4 + 7) ^2 + (8 + 3) ^2 = " + result2);
	}
}