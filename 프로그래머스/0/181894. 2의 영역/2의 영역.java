import java.util.*;
import java.util.stream.*;

class Solution {
	static final int TARGET = 2;

	public int[] solution(int[] arr) {
		List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());

		int startIdx = list.indexOf(TARGET);
		int endIdx = list.lastIndexOf(TARGET);
		if (startIdx == -1 && endIdx == -1) {
			return new int[] {-1};
		}
		List<Integer> resultList = list.subList(startIdx, endIdx + 1);

		return resultList.stream().mapToInt(Integer::intValue).toArray();
	}
}