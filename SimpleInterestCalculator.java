package com.codegnan.operatorexamples;

import java.util.Scanner;

public class SimpleInterestCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the principle amount");
		Double principle = sc.nextDouble();
		System.out.println("Enter the rate of interest");
		Double rate = sc.nextDouble();
		System.out.println("Enter the time in years");
		Double time = sc.nextDouble();
		double simpleInterest = (principle * rate * time)/100;
		double totalAmount = principle + simpleInterest;
		System.out.println("SimpleInterest is:"+simpleInterest);
		System.out.println("total Amount:"+totalAmount);
		sc.close();
		
		


	}

}
