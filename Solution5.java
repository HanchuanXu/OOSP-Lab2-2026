import java.util.Arrays;

/**
 * 题目5：统计非空子序列的数量，使子序列最小值与最大值之和不超过 target。
 * 题目来源：https://github.com/HanchuanXu/OOSP-Lab2-2026
 */
public class Solution5 {
    private static final int MOD = 1_000_000_007;
    private static final int MAX_N = 100_005;

    // pow2[i] 表示 2 的 i 次方对 MOD 取模后的结果。
    private final int[] pow2 = new int[MAX_N];

    public int numSubseq(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        pretreatment();
        Arrays.sort(nums);

        long answer = 0L;
        // 必须检查到最后一个元素：单个元素本身也可能构成合法子序列。
        for (int left = 0; left < nums.length && 2L * nums[left] <= target; left++) {
            int maxAllowed = target - nums[left];
            // upperBound 返回第一个大于 maxAllowed 的位置。
            int rightExclusive = binarySearch(nums, maxAllowed);
            int right = rightExclusive - 1;

            if (right >= left) {
                int exponent = right - left;
                answer = (answer + pow2[exponent]) % MOD;
            }
        }

        return (int) answer;
    }

    /** 预处理 2^i mod MOD。 */
    public void pretreatment() {
        pow2[0] = 1;
        for (int i = 1; i < MAX_N; i++) {
            // 使用 long 防止 int 左移溢出后再取模造成错误。
            pow2[i] = (int) ((pow2[i - 1] * 2L) % MOD);
        }
    }

    /**
     * 返回有序数组 nums 中第一个大于 target 的元素下标（upper bound）。
     * 若所有元素均不大于 target，则返回 nums.length。
     */
    public int binarySearch(int[] nums, int target) {
        int low = 0;
        int high = nums.length; // 半开区间 [low, high)

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
