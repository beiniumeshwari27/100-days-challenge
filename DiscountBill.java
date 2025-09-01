package com.codegnan.fundementals;
import java.util.Scanner;
public class DiscountBill {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
	   	System.out.println("enter a bill amount");
	   	double bill=scanner.nextDouble();
	   	double amount=(bill>1000)?bill*0.90:bill;
	   	System.out.println("result:"+amount);
	   	scanner.close();
	   	

	}

}
