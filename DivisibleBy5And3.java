package com.codegnan.fundementals;
import java.util.Scanner;
public class DivisibleBy5And3 {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
	   	System.out.println("enter a number");
	   	int num=scanner.nextInt();
	   	String result=(num%5==0&&num%3==0)?"divisible by both 5and3":"notdivisible by both 5and3";
	   	System.out.println(result);
	   	scanner.close();
	}

}
