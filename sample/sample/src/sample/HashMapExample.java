package sample;

import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import java.util.Iterator;

public class HashMapExample {
	public static void main(String[]args) {
		Map<String,Integer> data = new HashMap<String,Integer>();
		data.put("java", 4567);
		data.put("sutherlan", 45567);
		data.put("generala", 456557);
		data.put("jyaa",14567);
		System.out.println(data);
		Set<Map.Entry<String,Integer>>set = data.entrySet();
		Iterator<Map.Entry<String,Integer>> itr = set.iterator();
		while(itr.hasNext())
		System.out.println(itr.next());
	}
	

}
