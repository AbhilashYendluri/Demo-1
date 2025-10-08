package api_gateway.practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Java8Features {

	public static void main(String[] args) {
		String str = "Java Keywords";
		String[] split = str.split(" ");

		List<String> arrayList = Arrays.asList(split);
		String collect = arrayList.stream().map(word -> word.toUpperCase()).collect(Collectors.joining(" "));

		Map<String, Integer> map = new HashMap<>();

		for (String word : split) {

			if (map.get(word) != null) {
				map.put(word, map.get(word) + 1);
			} else
				map.put(word, 1);
		}

		map.forEach((key, value) -> {
		});

		Map<String, Long> wordCount = Arrays.stream(split)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		
		
		
		String s1 = "Java T point";
		
		char[] cs = s1.toCharArray();
		
		String s2 = "";
		
		for(int i = cs.length -1; i >=0; i--) {
			s2 += cs[i];
		}
		System.out.println(s2);
		
		
		
		

	}

}
