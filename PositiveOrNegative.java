package com.codegnan.fundementals;
import java.util.Scanner;
public class PositiveOrNegative {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
	   	System.out.println("enter a number");
	   	int num=scanner.nextInt();
	   	String result=(num>0)?"Positive":(num<0)?"Negative":"Zero";
	   	System.out.println(result);
	   	scanner.close();
	   	
	}

}
