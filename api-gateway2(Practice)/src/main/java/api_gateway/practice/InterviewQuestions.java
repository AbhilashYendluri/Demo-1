package api_gateway.practice;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.function.Function;
import java.util.stream.Collectors;

public class InterviewQuestions {

	public static void main(String[] args) {

//		Count the Number of Words in a Sentence
//		Input: "Hello world from Java"

		String str = "Hello";
		char[] chars = new char[str.length()];
		for (int i = 0; i < str.length(); i++) {
			chars[i] = str.toCharArray()[i];
		}
		for (int i = str.length() - 1; i >= 0; i--) {
			char c = chars[i];
		}

		for (int number = 2; number <= 100; number++) {
			Boolean isPrime = true;
			for (int i = 2; i < number / 2; i++) {
				if (number % i == 0) {
					isPrime = false;
					break;
				}
			}
			if (isPrime) {

			}
		}

		int a = 0, b = 1;
		for (int i = 0; i <= 10; i++) {
			int next = a + b;
			a = b;
			b = next;
		}
		
		String string = "Interview";
		Map<Character, Integer> map = new HashMap<>();
		char[] charArray = string.toCharArray();
		for (Character cha : charArray) {
			if (map.get(cha) != null)
				map.put(cha, map.get(cha) + 1);
			else
				map.put(cha, 1);
		}
		for (Character cha : charArray) {
			if (map.get(cha) != 1) {
			}
		}
		
		List<Integer> list = Arrays.asList(1,2,3,4,4,5,5,6,7,6,7);
		
		Set<Integer> unique = new HashSet<>();
		Set<Integer> duplicate = new HashSet<>();
		
		list.stream().forEach(number->{
			boolean add = unique.add(number);
			if(add == false)
				duplicate.add(number);
		});
		
		System.out.println("unique :"+unique);
		System.out.println("duplicate :"+duplicate);
		
		Stack<Integer> stack = new Stack();
		
		stack.peek();
		

	}

}
