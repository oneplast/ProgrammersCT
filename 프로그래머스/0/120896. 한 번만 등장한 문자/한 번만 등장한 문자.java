import java.util.stream.*;

class Solution {
    static final int ALPHA_CNT = 26;

    public String solution(String s) {
        int[] alphaCnt = new int[ALPHA_CNT];
        s.chars().forEach(c -> alphaCnt[c - 'a']++);

        return IntStream.range(0, ALPHA_CNT)
                .filter(i -> alphaCnt[i] == 1)
                .mapToObj(i -> String.valueOf((char) (i + 'a')))
                .sorted()
                .collect(Collectors.joining());
    }
}
