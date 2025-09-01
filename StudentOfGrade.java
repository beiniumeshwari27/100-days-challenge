package com.codegnan.fundementals;
import java.util.Scanner;
public class StudentOfGrade {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the marks:");
		int marks=scanner.nextInt();
		char grade=(marks>=90)?'o':(marks>=80)?'s':(marks>=70)?'a':(marks>=60)?'b':(marks>=50)?'c':(marks>=40)?'d':'f';
		System.out.println("student:"+grade);
		scanner.close();

	}

}
