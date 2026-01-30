package Lab2;
import java.util.Scanner;

public class Bai1_PTB1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap he so a va b:");
		double a= sc.nextDouble();
		double b= sc.nextDouble();
		if(a==0) {
			if(b==0) {
				System.out.println("Phuong trinh vo so nghiem");
			}
			else System.out.println("Phuong trinh vo nghiem");
		}
		else {
			double x=-b/a;
			System.out.println("Nghiem cua phuong trinh:"+x);
		}
	}
}
