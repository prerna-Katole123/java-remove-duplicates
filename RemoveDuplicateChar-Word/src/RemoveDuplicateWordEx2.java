import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateWordEx2 {
public static void main(String[] args) {
	String sentence="hello hello world world java";
	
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
	
	System.out.println("after removing duplicates:" +result);

}
}
