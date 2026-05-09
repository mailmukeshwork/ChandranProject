package org.day15stringtypes;

public class LearnStringTypes {

//	2 types- 
//	1. string literals
//	2. non- literals

	String str = "mukesh"; // string literal

	String str1 = new String("mukesh"); // non literal

//	immutable ---> not changing ---> String ---> new object memory
//	muttable ---> change

//	String ---> new object memory
//	String constant pool memory ---> inside heap memory

	public static void main(String[] args) {

		String s = "java";
		int hashCode = s.hashCode();
		System.out.println(hashCode);

		String s1 = "java";
		int hashCode2 = s1.hashCode();
		System.out.println(hashCode2);

		System.out.println(s == s1);

		System.out.println(s.equals(s1));
//		in string, == ---> will check the memory address

//		mutable
//		2types of String Classes
//		1. StirngBuilder: C
//		2. StringBuffer :C

//		synchronized,secured, slow
		StringBuffer sb = new StringBuffer("python");
		int hashCode3 = sb.hashCode();
		System.out.println(hashCode3);

		StringBuffer sb1 = new StringBuffer("python");
		int hashCode4 = sb1.hashCode();
		System.out.println(hashCode4);

//		System.out.println(sb==sb1);
//		== --> checks the memory address
//		.equals() ---> it will check the content

		boolean equals = sb.equals(sb1);
		System.out.println(equals);
//		System.out.println(sb.equals(sb1));

		System.out.println(sb.toString().equals(sb1.toString())); // true ✅

//		asynzhronized, not thread safe, very fast
		StringBuilder sbuild = new StringBuilder("java");
		int hashCode5 = sbuild.hashCode();
		System.out.println(hashCode5);

		StringBuilder sbuild1 = new StringBuilder("python");
		int hashCode6 = sbuild1.hashCode();
		System.out.println(hashCode6);

//		.append() ---> to concat two strings value

//		StringBuffer append = sb.append(sbuild);
//		System.out.println(append+" ");
//		
//		StringBuilder append2 = sbuild.append(sb);
//		System.out.println(append2);

		if (s.equals(sb)) {
			System.out.println(true);
		} else {
			System.out.println(false);
		}

	}

}
