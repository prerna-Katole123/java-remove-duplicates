import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateChar2 {
public static void main(String[] args) {
	String str="helloooo world!!!!";
	
	Set<Character> set=new LinkedHashSet<>();
	
	for(Character c:str.toCharArray())
	{
		set.add(c);
	}
	//we use stringbuilder so we can modify same object
	StringBuilder result=new StringBuilder();
	for(Character c:set)
	{
		result.append(c);
	}
	
	System.out.println("after removing duplicates:"+result);
}
}
