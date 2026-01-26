package Lab1;
import java.util.Scanner;

public class Bai3_TheTich {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap canh khoi lap phuong:");
		double a = sc.nextDouble();
		double tt = a*a*a;
		System.out.println("The tich khoi lap phuong:"+tt);
	}

}
