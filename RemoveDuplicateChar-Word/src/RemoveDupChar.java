import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDupChar {
public static void main(String[] args) {
	String str="mississippi";
	
	Set<Character> set=new LinkedHashSet<>();
	
	for(Character c:str.toCharArray())
	{
		set.add(c);
	}
	
	StringBuilder result=new StringBuilder();
	for(Character c:set)
	{
		result.append(c);
	}
	System.out.println("after removing duplicates:"+result);
}
}
