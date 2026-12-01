import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Solution10（分数加减运算）的单元测试类
 * 学号：2024130115    题号：10    测试框架：JUnit 4
 *
 * 测试用例设计的总体原则：
 * 1. 等价类划分原则：
 *    - 按“分数个数”划分：只有 1 个分数 / 2 个分数 / 多个分数（最多 10 个）；
 *    - 按“首个分数的符号”划分：首个分数为正（省略 '+'）/ 首个分数为负（带 '-'）；
 *    - 按“运算符”划分：只含 '+' / 只含 '-' / '+' 与 '-' 混合；
 *    - 按“计算结果”划分：结果为 0 / 结果为正 / 结果为负 / 结果为整数（分母为 1）/ 结果需要约分。
 * 2. 边界值分析原则：
 *    - 分子、分母取值范围 [1,10] 的边界：1 和 10（10 为两位数，可检验多位数字的读取）；
 *    - 分数个数范围 [1,10] 的边界：1 个分数和 10 个分数。
 * 3. 错误推测原则：
 *    - 针对已修复的缺陷设计用例：符号判断错误、读取分子时数组越界、读取分母时数字累加错误、
 *      输出格式中分子与分母之间的分隔符错误，确保这些缺陷不会再次出现。
 */
public class L2024130115_10_Test {

    private Solution10 solution;

    @Before
    public void setUp() {
        solution = new Solution10();
    }

    /**
     * 测试目的：验证题目给出的示例 1，两个互为相反数的分数相加，结果为 0 时应输出 "0/1"。
     * 测试用例：expression = "-1/2+1/2"，期望输出 "0/1"。
     */
    @Test
    public void testExample1ResultIsZero() {
        assertEquals("0/1", solution.fractionAddition("-1/2+1/2"));
    }

    /**
     * 测试目的：验证题目给出的示例 2，多个分数的加法运算，首个分数为负数。
     * 测试用例：expression = "-1/2+1/2+1/3"，期望输出 "1/3"。
     */
    @Test
    public void testExample2MultipleFractions() {
        assertEquals("1/3", solution.fractionAddition("-1/2+1/2+1/3"));
    }

    /**
     * 测试目的：验证题目给出的示例 3，减法运算且结果为负数，负号应出现在分子上。
     * 测试用例：expression = "1/3-1/2"，期望输出 "-1/6"。
     */
    @Test
    public void testExample3NegativeResult() {
        assertEquals("-1/6", solution.fractionAddition("1/3-1/2"));
    }

    /**
     * 测试目的：验证只有一个正分数的情况（分数个数的下边界），
     *          同时检验读取最后一个分数时不会发生数组越界（对应修复 2）。
     * 测试用例：expression = "3/4"，期望输出 "3/4"。
     */
    @Test
    public void testSinglePositiveFraction() {
        assertEquals("3/4", solution.fractionAddition("3/4"));
    }

    /**
     * 测试目的：验证只有一个负分数的情况，检验负号的识别（对应修复 1）。
     * 测试用例：expression = "-3/4"，期望输出 "-3/4"。
     */
    @Test
    public void testSingleNegativeFraction() {
        assertEquals("-3/4", solution.fractionAddition("-3/4"));
    }

    /**
     * 测试目的：验证 '+' 号表示正数、'-' 号表示负数（对应修复 1）。
     * 测试用例：
     *   "1/2+1/3" 期望输出 "5/6"；
     *   "1/2-1/3" 期望输出 "1/6"。
     */
    @Test
    public void testPlusAndMinusSign() {
        assertEquals("5/6", solution.fractionAddition("1/2+1/3"));
        assertEquals("1/6", solution.fractionAddition("1/2-1/3"));
    }

    /**
     * 测试目的：验证全部为负数的减法运算。
     * 测试用例：expression = "-1/3-1/3"，期望输出 "-2/3"。
     */
    @Test
    public void testAllNegativeFractions() {
        assertEquals("-2/3", solution.fractionAddition("-1/3-1/3"));
    }

    /**
     * 测试目的：验证计算结果需要约分的情况，输出必须为最简分数。
     * 测试用例：
     *   "1/4+1/4" 期望输出 "1/2"；
     *   "1/6+1/3" 期望输出 "1/2"。
     */
    @Test
    public void testResultIsReduced() {
        assertEquals("1/2", solution.fractionAddition("1/4+1/4"));
        assertEquals("1/2", solution.fractionAddition("1/6+1/3"));
    }

    /**
     * 测试目的：验证结果为整数时，需要转换为分母为 1 的分数形式。
     * 测试用例：
     *   "1/2+1/2" 期望输出 "1/1"；
     *   "-1/2-1/2" 期望输出 "-1/1"；
     *   "5/1" 期望输出 "5/1"（分母为 1 的输入）。
     */
    @Test
    public void testIntegerResult() {
        assertEquals("1/1", solution.fractionAddition("1/2+1/2"));
        assertEquals("-1/1", solution.fractionAddition("-1/2-1/2"));
        assertEquals("5/1", solution.fractionAddition("5/1"));
    }

    /**
     * 测试目的：验证分子、分母取边界值 10（两位数）时能被正确读取（对应修复 3）。
     * 测试用例：
     *   "1/10+1/10" 期望输出 "1/5"；
     *   "10/1-1/10" 期望输出 "99/10"；
     *   "10/3" 期望输出 "10/3"。
     */
    @Test
    public void testTwoDigitNumbers() {
        assertEquals("1/5", solution.fractionAddition("1/10+1/10"));
        assertEquals("99/10", solution.fractionAddition("10/1-1/10"));
        assertEquals("10/3", solution.fractionAddition("10/3"));
    }

    /**
     * 测试目的：验证分数个数达到上边界 10 个时的计算结果。
     * 测试用例：10 个 "1/10" 相加，即 "1/10+1/10+...+1/10"，期望输出 "1/1"。
     */
    @Test
    public void testMaxNumberOfFractions() {
        String expression = "1/10+1/10+1/10+1/10+1/10+1/10+1/10+1/10+1/10+1/10";
        assertEquals("1/1", solution.fractionAddition(expression));
    }

    /**
     * 测试目的：验证 '+' 与 '-' 混合、分母各不相同的综合运算。
     * 测试用例：expression = "1/2-1/3+1/4-1/5"，期望输出 "13/60"。
     */
    @Test
    public void testMixedOperators() {
        assertEquals("13/60", solution.fractionAddition("1/2-1/3+1/4-1/5"));
    }

    /**
     * 测试目的：验证输出格式中分子与分母之间使用 '/' 分隔，而不是空格（对应修复 4）。
     * 测试用例：expression = "2/3"，期望输出中包含 '/' 且不包含空格。
     */
    @Test
    public void testOutputFormat() {
        String result = solution.fractionAddition("2/3");
        assertTrue(result.contains("/"));
        assertTrue(!result.contains(" "));
    }

    /**
     * 测试目的：验证辅助方法 gcd（最大公约数）的正确性。
     * 测试用例：gcd(12, 18) = 6；gcd(7, 3) = 1；gcd(5, 5) = 5；gcd(1, 10) = 1。
     */
    @Test
    public void testGcd() {
        assertEquals(6, solution.gcd(12, 18));
        assertEquals(1, solution.gcd(7, 3));
        assertEquals(5, solution.gcd(5, 5));
        assertEquals(1, solution.gcd(1, 10));
    }
}
