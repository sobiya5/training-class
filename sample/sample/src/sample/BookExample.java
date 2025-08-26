package sample;

import java.util.HashMap;
import java.util.Map;
public class BookExample {
	public static void main(String[]args) {
		Map<Integer,Book> bookMap = new HashMap<>();
		bookMap.put(4,new Book (1,"java", 45.0));
		bookMap.put(5,new Book (7,"english",45.6));
		bookMap.put(2,new Book (8,"math",4.56));
		System.out.println(bookMap);
		for(Map.Entry<Integer,Book> entry:bookMap.entrySet()) {
		System.out.println("Book" + entry.getKey()+"details:") ;
		entry.getValue().display();
		System.out.println("...................");
	}
	
	}
}
