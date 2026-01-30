import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateWord {
public static void main(String[] args) {
	String sentence="apple banana apple grapes chickoo grapes";
	
	String[] words=sentence.split(" ");
	
	Set<String> set=new LinkedHashSet<>();
	
	for(String word:words)
	{
		set.add(word);
	}
	
	StringBuilder result=new StringBuilder();
	
	for(String word:set)
	{
		result.append(word).append(" ");
		
	}
	
	System.out.println("after removing duplicate words:"+result);
}
}
