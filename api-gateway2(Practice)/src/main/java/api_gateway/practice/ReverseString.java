package api_gateway.practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ReverseString {
	
	public static void main(String[] args) {
		
		String string = "abcd";
		StringBuilder strBuilder = new StringBuilder(string);
		StringBuilder reverse = strBuilder.reverse();

		int a = 10, b = 20;
		a = a+b;
		b = a-b;
		a = a-b;
		
		String str = "Java is fun and Java is powerful";
		String[] words = str.toLowerCase().split(" ");
		
		String lowerCase = str.trim().toLowerCase();
		char[] charArray = lowerCase.toCharArray();
		HashMap<Character, Integer> hashMap = new HashMap<>();
		for (char word : charArray) {
			if (hashMap.containsKey(word)) {
				hashMap.put(word, hashMap.get(word) + 1);
			} else {
				hashMap.put(word, 1);
			}
		}
		hashMap.entrySet().stream().forEach(entry -> {
//			System.out.println (entry.getKey() + " : " + entry.getValue());
		});
		
		List<String> latest = Arrays.asList(str.toLowerCase().split(" "));
	
		Map<String,Long> map = latest.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		
		map.forEach((word1,count)->
		System.out.println(word1+" "+count));
	
	}

}

	