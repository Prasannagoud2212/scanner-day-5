package com.codegnan.operatorexamples;

import java.util.Scanner;

public class CompoundInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the principle amount");
		double principle = sc.nextDouble();
		System.out.println("Enter the rate of interest");
		double rate = sc.nextDouble();
		System.out.println("Enter the time in years");
		double time = sc.nextDouble();
		double Amount = principle * Math.pow((1 + rate/100), time);
		double compoundInterest = Amount - principle;
		System.out.printf("compoundInterest: %.2f%n", compoundInterest);
		System.out.printf("Total Amount: %.2f%n", Amount);
		sc.close();
		

	}

}
