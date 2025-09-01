package com.codegnan.fundementals;

import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		        System.out.println("enter radius:");
		int radius=scanner.nextInt();
		double area=3.14*radius*radius;
		System.out.println("Area of Circle is:"+area);
		scanner.close();

	}

}
