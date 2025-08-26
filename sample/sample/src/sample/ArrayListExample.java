package sample;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample {
	public static void main(String[]agrs) {
		ArrayList list = new ArrayList();
		list.add(456);
		list.add(56.7);
		list.add("sutherland");
		list.add(null);
		System.out.println(list+ " "+list.size());
		list.add(1,"hyderabad");
		System.out.println(list+ " "+list.size());
		list.remove("sutherland");
		list.remove(Integer.valueOf(4560));
		System.out.println(list+ " "+list.size());
		Iterator itr = list.iterator();
		while (itr.hasNext()) {
			Object obj = itr.next();
			if(obj instanceof Integer)
				System.out.println(obj);
		}
	}

}
