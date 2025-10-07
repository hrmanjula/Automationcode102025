package Day1sept1;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class collectionexamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList mylist=new ArrayList();
		//adding data into arraylist
		mylist.add(100);//heterogeneous data allowed
		mylist.add('m');
		mylist.add("goodevening ");
		mylist.add(100.99);
		mylist.add(true);//duplicate elements are allowed
		mylist.add(null);//null values as well
		System.out.println(mylist);//we have preserved insertion order
		mylist.add(2,"manjula");
		System.out.println(mylist);
		mylist.remove(3);
		System.out.println(mylist);
		mylist.set(2, "manjula h r ");
		System.out.println(mylist);

	}

}
