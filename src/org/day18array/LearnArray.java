package org.day18array;

public class LearnArray {

//	Array? ---> [ ]
//	store multiple values in a single variable
//	index based ---> 0 to n-1
//	2 ways to declare
//	it can store only similar data types
//	declare the size ---> 5 , 2 ---> allocate memory for all 5
//	it will take the default value

//	Collection
//	List, Set, Map

	public static void main(String[] args) {

//		int arr = 10;

		int[] arr = new int[5];

//		1 2 3 4 5
//		index ---> 0 1 2 3 4

		arr[0] = 101;
		arr[1] = 102;
		arr[2] = 103;
		arr[3] = 104;
		arr[4] = 105;
		System.out.println(arr[1]);

//		enhanced loop
//		ForEach loop
//		will throw all the values one by one
//		arr ---> arr[0]
//		varName ---> 101
//		sys(101);

//		2nd time
//		arr[1] --> 102
//		varNAme --> 102
//		sysout(var=102)

//		3rd time
//		arr[2] ---> 103
//		varName = 103
//		sysout(var=103)

//		for(datatype refName : decalredVariable) {
//			
//		}
//		foreach loop
		for (int ref : arr) {
			System.out.println(ref);
		}

//		String[] names = new String[5];

		String[] names = { "mukesh", "revanth", "greeshma" };
//		index based

		System.out.println(names[1]);

		for (String ref : names) {
			System.out.println(ref);
		}

		int intLength = arr.length; // normal length based ---> 1 to n
		int stringLenght = names.length;

		System.out.println(intLength);

		System.out.println(stringLenght);

//		in array ---> length is a variable, not a method 

//		2D Array
//		2 dimensional
//		rows and columns

//		first [] ---> row
//		second [] ---> column
		int[][] twoD = new int[5][2];

		twoD[0][0] = 101;
		twoD[0][1] = 102;

		twoD[1][0] = 103;
		twoD[1][1] = 104;

		twoD[2][0] = 103;
		twoD[2][1] = 104;

		int[][] abc = {

				{ 101, 102 }, { 103, 104 }, { 105, 106 }, { 107, 108 }, { 109, 110 }

		};

		for (int[] ref : abc) {

			for (int a : ref) {
				System.out.println(a);
			}
		}

	}

}
