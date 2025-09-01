package com.codegnan.fundementals;
import java.util.Scanner;
public class StudentDetails {

	public static void main(String[] args) {
		        Scanner scanner=new Scanner(System.in);
		        System.out.println("enter student name:");
		         String name=scanner.next();
		        System.out.println("enter roll number:");
		       int rollNumber=scanner.nextInt();
		        System.out.println("enter age:");
		        int age=scanner.nextInt();
		        System.out.print("enter grade:");
		       String grade=scanner.next();
		       System.out.println("\n--- Student Details---");
		        System.out.println("Name:"+name);
		        System.out.println("Roll Number:"+rollNumber);
		        System.out.println("Age:"+age);
		        System.out.println("Grade:"+grade);
		        scanner.close();
		        
		    }
		}
	


