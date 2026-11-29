import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * 测试用例设计总体原则：
 * 1. 等价类划分：存在合法子序列、没有合法子序列、含重复元素、全部/部分元素可作为最大值；
 * 2. 边界值分析：单元素数组、答案为0、target恰好等于最小值与最大值之和；
 * 3. 大数据测试：检查取模和整数溢出处理是否正确。
 */
public class L2024113023_5_Test {

    /** 测试目的：验证题目示例1；用例 nums=[3,5,6,7], target=9，期望结果为4。 */
    @Test
    public void testExample1() {
        Solution5 solution = new Solution5();
        assertEquals(4, solution.numSubseq(new int[]{3, 5, 6, 7}, 9));
    }

    /** 测试目的：验证重复元素的计数；用例 nums=[3,3,6,8], target=10，期望结果为6。 */
    @Test
    public void testExample2WithDuplicates() {
        Solution5 solution = new Solution5();
        assertEquals(6, solution.numSubseq(new int[]{3, 3, 6, 8}, 10));
    }

    /** 测试目的：验证题目示例3；用例 nums=[2,3,3,4,6,7], target=12，期望结果为61。 */
    @Test
    public void testExample3() {
        Solution5 solution = new Solution5();
        assertEquals(61, solution.numSubseq(new int[]{2, 3, 3, 4, 6, 7}, 12));
    }

    /** 测试目的：验证单元素数组；用例 nums=[3], target=6，期望结果为1。 */
    @Test
    public void testSingleElementBoundary() {
        Solution5 solution = new Solution5();
        assertEquals(1, solution.numSubseq(new int[]{3}, 6));
    }

    /** 测试目的：验证不存在合法子序列；用例 nums=[3,4,5], target=5，期望结果为0。 */
    @Test
    public void testNoValidSubsequence() {
        Solution5 solution = new Solution5();
        assertEquals(0, solution.numSubseq(new int[]{3, 4, 5}, 5));
    }

    /** 测试目的：验证 target 边界及多个组合；用例 nums=[1,2,3], target=4，期望结果为5。 */
    @Test
    public void testTargetBoundary() {
        Solution5 solution = new Solution5();
        assertEquals(5, solution.numSubseq(new int[]{1, 2, 3}, 4));
    }

    /** 测试目的：验证 upper bound；分别覆盖目标值小于全部元素、等于数组元素和大于全部元素。 */
    @Test
    public void testBinarySearchBoundaries() {
        Solution5 solution = new Solution5();
        int[] sorted = {1, 3, 5, 7};
        assertEquals(0, solution.binarySearch(sorted, 0));
        assertEquals(3, solution.binarySearch(sorted, 5));
        assertEquals(4, solution.binarySearch(sorted, 9));
    }

    /** 测试目的：验证大规模计数时取模和 long 运算正确；1000个1、target=2。 */
    @Test
    public void testLargeCountModulo() {
        Solution5 solution = new Solution5();
        int[] nums = new int[1000];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = 1;
        }
        assertEquals(688423209, solution.numSubseq(nums, 2));
    }
}
