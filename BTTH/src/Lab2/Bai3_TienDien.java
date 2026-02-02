package Lab2;
import java.util.Scanner;

public class Bai3_TienDien {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Nhap vao chi so tien dien cua thang:");
		int x = sc.nextInt();
		if(x<50) {
			System.out.println("So tien dien thang nay:"+(x*1000));
		}
		else {
			System.out.println("So tien dien thang nay:"+((x*1000)+(x-50)*1200));
		}

	}

}
