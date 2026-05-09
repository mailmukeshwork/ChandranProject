package org.day17stringmethods;

public class LearnStringMethods {

	public static void main(String[] args) {

//		String s = "java programming";

		String str = new String("java programming");

		int length = str.length(); // it will return the length of the string
		System.out.println(length);

//		length --->  1 to n
//		index ---> 0 to n-1
//		
//		1 to 5
//		n-1
//		0 1 2 3 4

		int indexOf = str.indexOf('a');
		System.out.println(indexOf);

		int lastIndexOf = str.lastIndexOf('r');
		System.out.println(lastIndexOf);

		int indexOf2 = str.indexOf('a', 6);
		System.out.println(indexOf2);

		int lastIndexOf2 = str.lastIndexOf('r', 8);
		System.out.println(lastIndexOf2);

		char charAt = str.charAt(15);
		System.out.println(charAt);

		boolean contains = str.contains("java");
		System.out.println(contains);

//		char --> one single character
//		String ---> multiple characters ---> sequence

		boolean empty = str.isEmpty();
		System.out.println(empty);

		boolean startsWith = str.startsWith("bca");
		System.out.println(startsWith);

		boolean endsWith = str.endsWith("in");
		System.out.println(endsWith);

//		String replace = str.replace('a', 'z');
//		System.out.println(replace);

		String replace = str.replace(" ", ",");
		System.out.println(replace);

//		str.trim() ---> it removes only the trailing spaces

		String s = "       Java programming        ";
		System.out.println(s);

		s = s.trim();
		System.out.println(s);

		boolean equals = str.equals(s);
		System.out.println(equals);

		boolean equalsIgnoreCase = str.equalsIgnoreCase(s);
		System.out.println(equalsIgnoreCase);

		String upperCase = str.toUpperCase();
		System.out.println(upperCase);

		int indexOf3 = str.indexOf('r');
		System.out.println(indexOf3);

		String lowerCase = str.toLowerCase();
		System.out.println(lowerCase);

		System.out.println(str.hashCode());// returns the memory address
		System.out.println(System.identityHashCode(str)); // it wil return the memory address

//		String substring = str.substring(3);
//		System.out.println(substring);

		String substring = str.substring(2, 11);
		System.out.println(substring);

//		string
//		java programming

//		substring ---> programming
//		va program
		
		String[] split = str.split(" ");
		System.out.println(split[1]);

	}

}
