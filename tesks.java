import java.util.Locale;
import java.util.Scanner;

public class tesks {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double x, z, result;
		String op, conti;
		/* x is the variable that contain the first number.
		 * z is the variable that contain the second number.
		 * op is the variable that will contain the math operation.
		 * conti is the variable that will contain the answer of the user about keep going or not.
		 */
		
		
		x = sc.nextDouble();
		op = sc.next();
		z = sc.nextDouble();
		
		switch (op) {
		
		case "+" :
			result = x + z;
			System.out.println(result);
		
			break;
			
		case "-": 
			result = x - z;
			System.out.println(result);
		
			break;
			
			
		case "x": 
			result = x * z;
			System.out.println(result);
		
			break;
			
		case "÷":
			result = x / z;
			System.out.println(result);
		
			break;
			
		case "pow":
			result = Math.pow(x,z);
			System.out.println(result);
		
			break;
			
		default :
			System.out.println("This operation is not valid");
			
			break;
			
		}
		
		System.out.println("type leave to stop or any word to continue");
		System.out.println("Do you want to continue calculing?");
		conti = sc.next();
		
		while ( !conti.equals("leave") ) {
			
			x = sc.nextDouble();
			op = sc.next();
			z = sc.nextDouble();
			
			switch (op) {
			
			case "+" :
				result = x + z;
				System.out.println(result);
			
				break;
				
			case "-": 
				result = x - z;
				System.out.println(result);
			
				break;
				
				
			case "x": 
				result = x * z;
				System.out.println(result);
			
				break;
				
			case "÷":
				result = x / z;
				System.out.println(result);
			
				break;
				
			case "pow":
				result = Math.pow(x,z);
				System.out.println(result);
			
				break;
				
			default :
				System.out.println("This operation is not valid");
				
				break;
			}
			
			System.out.println("type leave to leave");
			System.out.println("Do you want to continue calculing?");
			conti = sc.next();
			
		}
		
		System.out.println("Thanks for testing the calculator");
		
		
		
		sc.close();
	}
}
