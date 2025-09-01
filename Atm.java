package com.codegnan.fundementals;
import java.util.Scanner;
public class Atm {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		double accountBalance=50000.0;
		System.out.println("enter withdraw account:");
		double withdrawAmount=scanner.nextDouble();
		if(withdrawAmount<=accountBalance) {
			accountBalance-=withdrawAmount;
			System.out.println("withdrawn succesfully:+withdraw:"+accountBalance);
		}else {
			System.out.println("Insufficient funds");
				
			}
		scanner.close();


			
		}
		

	}


