package iuh.fit.se;

import java.util.Scanner;

/**
 * @description: Main class for testing Rectangle class
 * @author: Trịnh Tuấn Kiệt
 * @version: 1.0
 * @created: 01-Sep-2025
 */
public class TestRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        double l = sc.nextDouble();
        System.out.print("Enter width: ");
        double w = sc.nextDouble();

        Rectangle rect = new Rectangle(l, w);
        System.out.println("Perimeter: " + rect.getPerimeter());
        System.out.println("Area: " + rect.getArea());
        System.out.println(rect.toString());

        sc.close();
    }
}
