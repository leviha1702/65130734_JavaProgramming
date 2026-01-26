package Lab1;
import java.util.Scanner;

public class Bai2_ChuViDT {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap chieu dai va chieu rong hinh chu nhat:");
		double cd = sc.nextDouble();
		double cr = sc.nextDouble();
		double cv = cd+cr;
		double dt = cd*cr;
		System.out.println("Chu vi hinh chu nhat:"+cv);
		System.out.println("Dien tich hinh chu nhat:"+dt);
		//c1
		double min = 0;
		if(cd<cr) {
			min = cd;
		}
		else min = cr;
		System.out.println("Canh nho cua hinh chu nhat:"+min);
		//c2
		System.out.println("Canh nho cua hinh chu nhat:"+Math.min(cd, cr));
		
	}

}
