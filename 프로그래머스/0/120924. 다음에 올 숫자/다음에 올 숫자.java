import java.util.stream.*;

class Solution {
    public int solution(int[] common) {
        int diff = common[1] - common[0];
        int lastIdx = common.length - 1;
        boolean divisionFlag = IntStream.range(0, lastIdx)
                .anyMatch(i -> common[i + 1] - common[i] != diff);

        return divisionFlag
                ? common[lastIdx] * (common[1] / common[0])
                : common[lastIdx] + diff;
    }
}