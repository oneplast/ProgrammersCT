import java.util.*;

class Solution {
	public int solution(int[] array, int n) {
		Integer[] boxedArray = Arrays.stream(array).boxed().toArray(Integer[]::new);
		Arrays.sort(boxedArray, Comparator.comparingInt((Integer a) -> Math.abs(a - n)).thenComparingInt(a -> a));

		return boxedArray[0];
	}
}