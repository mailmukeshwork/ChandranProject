package org.day21set;

import java.util.HashSet;
import java.util.*;

public class LearnSet {

//	Collection : Super Interface

//	2.Set : Interface ---> it will not allow duplicates, it allows only unique values
//	-HashSet ---> prints in random manner
//	-LinkedHashSet ---> prints in insertion order ---> FIFO
//	-TreeSet ---> Only similar data type ---> print in ascending order
//generics ---> to restrict the data type <WrapperClasses>
//	length based

	public static void main(String[] args) {

		Set s = new LinkedHashSet();

		s.add(101);
		s.add("revanth");
		s.add(9988776655L);
		s.add(101);

		System.out.println(s);

//		for (Object values : s) {
//
//			if (values.equals("revanth")) {
//				System.out.println(values);
//			}
//
//		}

//		List li = new ArrayList(s);
//		System.out.println(li.get(1));

		int size = s.size();
		System.out.println(size);

//		s.clear();
//		System.out.println(s);

//		boolean empty = s.isEmpty();
//		System.out.println(empty);

		s.add("Anna Uni");
		System.out.println(s);

		boolean remove = s.remove(9988776655L);
		System.out.println(remove);

		System.out.println(s);

		int hashCode = s.hashCode();
		System.out.println(hashCode);
		System.out.println(System.identityHashCode(s));

		boolean contains = s.contains(1013);
		System.out.println(contains);

		List li = new ArrayList();
		li.add(102);
		li.add("greeshma");
		li.add("Madras Uni");

		boolean all = s.addAll(li);
		System.out.println(all);

		System.out.println(s);
		System.out.println(li);

//		s.retainAll(li); //compares both and retains the common values
//		System.out.println(retainAll);
//		System.out.println(s);

		s.removeAll(li);
		System.out.println(s);

		Set<Integer> s1 = new TreeSet();
		s1.add(101);
		s1.add(105);
		s1.add(546);
		s1.add(123);

		System.out.println(s1);

		Set<String> s2 = new TreeSet();
		s2.add("Mango");
		s2.add("apple");
		s2.add("orange");

		System.out.println(s2);

	}

}
