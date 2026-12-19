package array;
import java.util.*;
public class array1 {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("chandan");
		s.add("manoj");
		s.add("tharak");
		s.add("gokul");
		System.out.println("students"+s);
		System.out.println(s.get(0)); 
		s.set(1,"kiran");
		System.out.println("students"+s);
		s.remove("manoj");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		System.out.println("is chandan present"+s.contains("chandan"));
		
	}

}
