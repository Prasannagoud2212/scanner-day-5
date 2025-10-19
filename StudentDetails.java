package com.codegnan.operatorexamples;

import java.util.Scanner;

public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name:");
		String name = sc.nextLine();
		System.out.println("Enter RollNumber");
		int rollNumber = sc.nextInt();
		System.out.println("Enter age");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter grade: ");
		String grade = sc.nextLine();
		System.out.println("\n---StudentDetails---");
		System.out.println("Name:" + name);
		System.out.println("RollNumber:" + rollNumber);
		System.out.println("age:" + age);
		System.out.println("Grade:" + grade);
		sc.close();

	}

}
