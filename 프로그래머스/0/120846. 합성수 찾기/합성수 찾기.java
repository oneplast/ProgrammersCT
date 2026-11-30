import java.util.stream.*;

class Solution {
	boolean[] isComposited;

	public int solution(int n) {
		isComposited = new boolean[n + 1];
		fillComposited(n);

		return (int) IntStream.rangeClosed(2, n)
			.filter(i -> isComposited[i])
			.count();
	}

	private void fillComposited(int n) {
		for (int i = 2; i * i <= n; i++) {
			if (isComposited[i]) {
				continue;
			}

			for (int j = i * i; j <= n; j += i) {
				isComposited[j] = true;
			}
		}
	}
}