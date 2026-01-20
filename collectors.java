package Cursor;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class collectors {

	public static void main(String[] args) {
		List<Integer> list1 = List.of(10, 15, 20, 25, 30);
        List<Integer> result1 =
		        list1.stream()
		            .filter(n -> n % 2 == 0)
		            .toList();
		System.out.println(result1); 
		
		List<String> list2 = List.of("java", "spring", "boot");

		List<String> result2 =
		        list2.stream()
		            .map(String::toUpperCase)
		            .toList();
		
		List<Integer> list3 = List.of(2, 3, 4);

		List<Integer> result3 =
		        list3.stream()
		            .map(n -> n * n)
		            .toList();
		
		List<String> list4 = Arrays.asList("A", null, "B", null, "C");
		List<String> result4 =
		        list4.stream()
		            .filter(Objects::nonNull)
		            .toList();
		
		List<Integer> list = List.of(10, 60, 80, 30, 90);

		long count =
		        list.stream()
		            .filter(n -> n > 50)
		            .count();
		
		List<Integer> result6 =
		        List.of(5,1,4,2).stream()
		            .sorted()
		            .toList();
		
		List<String> result7 =
		        List.of("Banana","Apple","Mango").stream()
		            .sorted(Comparator.reverseOrder())
		            .toList();
		
		List<Integer> result8 =
		        List.of(1,2,2,3,3,4).stream()
		            .distinct()
		            .toList();

	}

}
