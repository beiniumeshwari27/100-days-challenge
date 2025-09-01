package com.codegnan.fundementals;
import java.util.Scanner;
public class EvenOrOdd {

	public static void main(String[] args) {
		   Scanner scanner=new Scanner(System.in);
		   System.out.println("enter the numbers");
		   int num=scanner.nextInt();
		   String result=num%2==0?"Even":"Odd";
		   System.out.println(result);
		   scanner.close();
		   

	}

}
