package org.day11loopingstatements;

public class LearnFor {

	public static void main(String[] args) {

//		for loop
//				step 1			step 2			step3
//		for(1.initialization ; 2.conditions ; inc/dec) {
////			logics //step3
//		}

//		1. initialization ---> declaring a value
//		data type var = value;

//		2. comparison, logical, boolean

//		3. inc/dec

//		1 to 10 i++ ---> i=i+1
//		for (int i = 1; i <= 10; i++) {
//
//			System.out.println(i);
//		}

//		10 to 1

//		for (int i = 10; i >= 1; i--) { // i-- ----> i=i-1
//			System.out.println(i);
//		}

//		while loop

//		1. initialize out of the loop
//		2. while(conditions){

//			logics

//		inc/dec
//		}

//		int a = 10;
//
//		while (a >= 1) {
//			System.out.println(a);
//			a--;
//		}

//		do while loop

//		1. initilaize out of the loop
//		2. do {
//			logics
//			inc/dec
//		}
//		3. while(conditions);

//		int b = 1;
//
//		do {
//			System.out.println(b);
//			b++;
//		} while (b >= 10);

//		nested loops

//		outer loop ----> row
//		inner loop ---> content
//		print left hand triangle
		
		 
	           

		int num = 1;

		for (int i = 5; i >= num; i--) { // outer loop ---> row

			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}

			System.out.println();
		}

//		printing pyramid

		int n = 5;

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}

			for (int k = 1; k <= 2 * i - 1; k++) {
				System.out.print("*");
			}

			System.out.println();
		}

	}
}
