import java.util.Scanner;

public class CalculaterApp {

	public static void main(String[] args) {

		Calcuator calc = new Calcuator();
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("何の計算を行いますか？");
			System.out.println("1:平方根　2：階乗　3：終了");
			int sc = scanner.nextInt();

			if (sc == 1) {
				System.out.println("数字を一つ入力してください(平方根)");
				double argument = scanner.nextDouble();
				calc.squareNumber(argument);
			} else if (sc == 2) {
				System.out.println("数字を一つ入力してください（階乗）");
				int argument2 = scanner.nextInt();
				calc.factorial(argument2);
			} else if(sc == 3){
				System.out.println("終了します。");
				break;
			} else {
				System.out.println("1～3を入力してください");
			}
		}

		scanner.close();
	}

}
