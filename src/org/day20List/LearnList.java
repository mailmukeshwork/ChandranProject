package org.day20List;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class LearnList {

//	Collection : Super Interface

//	1.List : Interface ---> allows duplicates/allows multiple data types
//		-ArrayList --> to retrieval of data is fast, storing data is slow,
//						asynchronized, not thread safe,  very fast
//		-LinkedList --> retrieval of data is slow, storing data is fast
//		-Vector ---> synchronized, threadsafe, slow
//	<>	
//	index based
//	generics ---> to restrict the data type <WrapperClasses>

//	indirect object-
//	InterfaceName objectName = new ClassName();

	public static void main(String[] args) {

		List li = new ArrayList();

		li.add(101); // 0
		li.add("Revanth"); // 1
		li.add(9988776655L); // 2
		li.add("Anna Uni"); // 3

		System.out.println(li);

		Object val = li.get(3);
//		System.out.println(val);

//		foreach loop / enhanced loop

//		for (Object values : li) {
//			System.out.println(values);
//		}

		li.add(3, "Apple");
		System.out.println(li);

//		Object remove = li.remove(0);
//		System.out.println(remove);

		System.out.println(li);

		li.remove(val);

//		li.addFirst();
//		li.addLast(val);

//		li.removeFirst();
//		li.removeLast();

//		li.clear();
//		System.out.println(li);

		boolean empty = li.isEmpty();
		System.out.println(empty);

		boolean contains = li.contains("revanth");
		System.out.println(contains);

		int hashCode = li.hashCode();
		System.out.println(hashCode);

		System.out.println(System.identityHashCode(li));

		int size = li.size();
		System.out.println(size);

		List li2 = new LinkedList();
		li2.add(102);
		li2.add("Greeshma");
		li2.add(9988776655L);
		li2.add("Madras Uni");

		System.out.println(li);
		System.out.println(li2);

		boolean all = li.addAll(li2); // merges two list into single list
//		li.addAll(2, li2);

		System.out.println(li);

//		li.retainAll(li2);
//		//compares two list and keeps the common values
//		System.out.println(li);

		li.removeAll(li2);
//		comapares two list and removes the common values
		System.out.println(li);
		
		
		
		List<Integer> li4 = new Vector<Integer>();
		
		li4.add(123123);
		li4.add(234234);
		
		
		List<String> ls = new LinkedList();
		
		ls.add("mukesh");
		ls.add("pooja");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
