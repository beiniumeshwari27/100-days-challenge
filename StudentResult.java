package com.codegnan.fundementals;
import java.util.Scanner;
public class StudentResult {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
	   	System.out.println("enter a student marks");
	   	int marks=scanner.nextInt();
	   	String result=(marks>=35)?"passs":"fail";
	   	System.out.println(result);
	   	scanner.close();

	}

}
