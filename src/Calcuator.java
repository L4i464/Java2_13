
public class  Calcuator{

	void squareNumber(double decimal) {
		double answer = decimal * decimal;
		System.out.println(answer);
	}
	
	void factorial(int number) {
		int answer = 1;
		
		for(int i = 1; i <= number; i++) {
			answer *= i;
		}
		
		System.out.println(answer);
	}
}
