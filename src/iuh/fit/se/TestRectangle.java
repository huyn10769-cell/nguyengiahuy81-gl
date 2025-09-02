package iuh.fit.se;
/* @description:  This class represents a bank with many bank accounts
* @author:  Nguyen Gia Huy
* @version: 1.0
* @created: 28-Aug-2025
*/
import java.util.Scanner;

public class TestRectangle {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        Rectangle r = new Rectangle(length, width);

        System.out.printf("%-10s|\t%-10s|\t%-10s|\t%-10s\n", "Length", "Width", "Area", "Perimeter");
        System.out.printf("%10.2f|\t%10.2f|\t%10.2f|\t%10.2f\n", r.getLength(), r.getWidth(), r.getArea(), r.getPerimeter());

        sc.close();
    }

}
