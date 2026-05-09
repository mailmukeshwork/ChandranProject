package org.day16returnconcept;

public class LearnReturn {

	private void add() {
		System.out.println(123);
	}

//	void means nothing ---> no return type

//	sysout() ---> print
//	return ---> it holds the value

	private int add1() {

		return 123; // last line
	}

	public int add2(int num) {
//		dynamic values
		return num;
	}

	public String add3(String name) {

		return name;
	}

	public long add4(long phNo) {
		return phNo;
	}

	public int[] add5(int[] arr) {

		return arr;
	}

	public static void main(String[] args) {

		LearnReturn lr = new LearnReturn();
		lr.add();

//		ctrl+2 press and release, then again press L
		int add1 = lr.add1();
		System.out.println(add1);

		int add2 = lr.add2(111213);
		System.out.println(add2);

		String add3 = lr.add3("Greeshma");
		System.out.println(add3);

		long add4 = lr.add4(9988776655L);
		System.out.println(add4);

		int[] arr1 = { 101, 102, 103, 104, 105 };

		int[] add5 = lr.add5(arr1);
		System.out.println(add5[1]);

		for (int i : add5) {
			System.out.println(i);
		}
	}

}
