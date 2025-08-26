package sample;

public class ArithmeticImp1 {
	public static void main(String[]args) {
		arithmetic ath = (x,y) -> {
			System.out.println("result");
			return x+y;
		};
		int a = ath.add(10,5);
		System.out.println(a);
		ath.display();
		arithmetic.message();
	
	}

};