package com.codegnan.fundementals;
import java.util.Scanner;
public class LeapYear {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
	   	System.out.println("enter a year");
	    int year=scanner.nextInt();
	    boolean isLeapYear=(year%4==0)&&(year%100!=0||year%400==0);
	   	String result=isLeapYear ?"is Leap Year":"Not a Leap Year";
	   	System.out.println(result);
	   	scanner.close();
	   	
		
	}

}
