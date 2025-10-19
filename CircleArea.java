package com.codegnan.operatorexamples;

import java.util.Scanner;

public class CircleArea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter radius of the crcle: ");
		double radius = sc.nextDouble();
		double area = Math.PI *radius * radius;
		System.out.printf("Area of the circle:%.2f\n",area);
		sc.close();

	}

}
