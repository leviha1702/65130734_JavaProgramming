package Lab1;
import java.util.Scanner;

public class Bai4_Delta {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
        System.out.print("Nhap he so a: ");
        double a = sc.nextDouble();

        System.out.print("Nhap he so b: ");
        double b = sc.nextDouble();

        System.out.print("Nhap he so c: ");
        double c = sc.nextDouble();

        double delta = Math.pow(b, 2) - 4 * a * c;

        System.out.println("\nDelta = " + delta);

        if (delta >= 0) {
            double canDelta = Math.sqrt(delta);
            System.out.println("Can delta = " + canDelta);
        } else {
            System.out.println("Delta am, khong co can delta trong so thuc.");
        }

        sc.close();

	}

}
