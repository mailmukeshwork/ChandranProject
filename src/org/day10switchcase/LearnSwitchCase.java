package org.day10switchcase;

public class LearnSwitchCase {

	public static void main(String[] args) {
//		switch case
//		syntax-
//		switch(condition) { //passing a variable
//		case check1:
////			logics
//			break;
//		
//		case check2:
////			logics
//			break;
//			
//		case checkn:
////			logics
//			breask;
//			
//		default:
////			logics
//			break;
//		}

//		== ---> checks the value
//		=== ---> strict equal check --->value and data type

		int num = 200000;

		switch (num) {// 10

//		10 ===25 f
		case 25:
			System.out.println("10 equals 25");
			break;

//			10 === 30  f
		case 30:
			System.out.println("10 is equals 30");
			break;

//		10 === 10   f	
		case 10:
			System.out.println("10 equals 10");
			break;

//			55 === 55   t
		case 55:
			System.out.println("10 equals 55");
			break;

		default:
			System.out.println("cases did not match");
			break;
		}

//		String

		String day = "MonDaY";

		day = day.toLowerCase();

		switch (day) {

		case "monday":
			System.out.println("today is Monday");
			break;

		case "tuesday":
			System.out.println("today is tuesday");
			break;

		case "wednessday":
			System.out.println("today is wednessday");
			break;

		default:
			System.out.println("days did not match");
			break;

		}

//		int a =10;
//		int b= 10;

//		a==b;

//		String ---> == --> check the memory address

//			.equals() ---> check the content

	}

}
