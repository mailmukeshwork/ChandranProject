package org.day19Collections;

import java.util.*;

public class CollectionIntro {

//	Collection ---> Java framework
//	to overcome array

//	Interface ---> indirect object

//	direct object-
//	ClassName objectName = new ClassName();

//	indirect object-
//	InterfaceName objectName = new ClassName();

//	Collection : Super Interface

//	3 interfaces

//	1.List : Interface ---> allows duplicates
//		-ArrayList --> to retrieval of data is fast, storing data is slow, asynchronized, not thread safe,  very fast
//		-LinkedList --> retrieval of data is slow, storing data is fast
//		-Vector ---> synchronized, threadsafe, slow
//	<>	
//	generics ---> to restrict the data type <WrapperClasses>

//	2.Set : Interface ---> it will not allow duplicates, it allows only unique values
//		-HashSet ---> prints in random manner
//		-LinkedHashSet ---> prints in insertion order ---> FIFO
//		-TreeSet ---> Only similar data type ---> print in ascending order
//	generics ---> to restrict the data type <WrapperClasses>

//	3.Map : Interface ---> (Key & value pair)
//	pair ---> 2 things ---> Key and Value
//	using generics ---> <WrapperClasses>
//	<key, value>
//	<Integer, String>
//	 	-HashMap ---> print in random manner
//		-LinkedHashMap ---> print in insertion order ---> fifo
//		-TreeMap ---> print in ascending order
//		-HashTable
//		-ConcurrentHashMap

//	giving the null values

//	data type    

//	byte
//	short
//	int
//	long
//	float
//	double
//	char
//	boolean

//	Wrapper Classes

//	Byte
//	Short
//	Integer
//	Long
//	Float
//	Double
//	Character
//	Boolean

	public static void main(String[] args) {

		List li = new ArrayList();

		List li2 = new LinkedList();

		List li3 = new Vector();

	}

}
