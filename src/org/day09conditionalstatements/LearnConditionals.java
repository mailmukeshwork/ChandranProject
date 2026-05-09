package org.day09conditionalstatements;

public class LearnConditionals {

//	if
//	else
//	else if
//	switch case

	public static void main(String[] args) {

//		if(conditions) {
//			conditions ---> using comparison operators, logical operators
//							boolean operators
//		}else{
//			
//	}

		int marks = 60;

		if (marks < 50 && marks > 40) {
//			logics
			System.out.println("greater than 50");
		}

		else if (marks > 70 || marks < 80) {
			System.out.println("lesser than 70");
		}

		else if (!(marks < 40)) {
			System.out.println("greater than 40");

		}

		else {
			System.out.println("student failed");
		}

//		boolean operators
		if (true) {
			System.out.println("it is true");
		} else {
			System.out.println("it is false");
		}

	}

}
