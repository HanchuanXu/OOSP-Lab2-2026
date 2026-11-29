import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试类 L2024130331_14_Test
 * 被测试对象：题号 14——复原 IP 地址（Solution14.java）
 *
 * ===== 测试用例设计的总体原则 =====
 * 1. 等价类划分：
 *    (1) 合法输入：长度在 4~12 之间、只含数字、能划分成四段且每段在 0~255 之间且无前导零，
 *        期望返回非空结果集合，且每个结果都是四段式合法地址；
 *    (2) 非法输入：长度小于 4 或大于 12、段值超过 255、出现前导零导致无法划分，
 *        期望返回空集合。
 * 2. 边界值分析：长度取下界 3、4（"0000"）与上界 12、13；
 *    段值取边界 0、255 附近（"256" 超出上限）。
 * 3. 前导零专项：字符串中出现 '0' 时该段只能为 "0"，用于验证题目中"不能含有前导 0"的约束。
 * 4. 结果集合比较方式：题目说明答案顺序任意，因此先排序再比较，避免因顺序不同造成误判。
 * 5. 可重复调用：同一 Solution 对象连续调用两次，结果规模必须一致，用于检查结果集合未被累加。
 */
class L2024130331_14_Test {

    private Solution solution;

    @BeforeEach
    void setUp() {
        solution = new Solution();
    }

    /** 统一排序，消除返回顺序的影响 */
    private List<String> sorted(List<String> list) {
        List<String> copy = Arrays.asList(list.toArray(new String[0]));
        copy.sort(String::compareTo);
        return copy;
    }

    /**
     * 测试目的：验证题目示例 1 的正确性。
     * 测试用例：s = "25525511135"（合法输入等价类，长度 11）。
     * 预期结果：["255.255.11.135", "255.255.111.35"]。
     */
    @Test
    @DisplayName("示例1：25525511135 应得到 2 个合法地址")
    void testExample1() {
        List<String> actual = solution.restoreIpAddresses("25525511135");
        assertEquals(Arrays.asList("255.255.11.135", "255.255.111.35"), sorted(actual));
    }

    /**
     * 测试目的：验证全零字符串与前导零规则、长度下界（4 位）。
     * 测试用例：s = "0000"（边界值：最短合法长度，全为 0）。
     * 预期结果：["0.0.0.0"]，且不能出现 "00.0.0.0" 之类的非法形式。
     */
    @Test
    @DisplayName("示例2：0000 应只得到 0.0.0.0")
    void testExample2AllZeros() {
        List<String> actual = solution.restoreIpAddresses("0000");
        assertEquals(Collections.singletonList("0.0.0.0"), actual);
    }

    /**
     * 测试目的：验证含 0 的多种划分方式，检验前导零分支与普通分支的组合。
     * 测试用例：s = "101023"（合法输入，含单零）。
     * 预期结果：共 5 个地址。
     */
    @Test
    @DisplayName("示例3：101023 应得到 5 个合法地址")
    void testExample3() {
        List<String> actual = solution.restoreIpAddresses("101023");
        List<String> expected = Arrays.asList(
                "1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3");
        assertEquals(expected, sorted(actual));
    }

    /**
     * 测试目的：验证含零串的划分，覆盖 "0.10.0.10" 与 "0.100.1.0" 两种含前导零段的形式。
     * 测试用例：s = "010010"（合法输入等价类中的特殊子类：以 0 开头）。
     * 预期结果：["0.10.0.10", "0.100.1.0"]。
     */
    @Test
    @DisplayName("前导零：010010 应得到 2 个合法地址")
    void testLeadingZero() {
        List<String> actual = solution.restoreIpAddresses("010010");
        assertEquals(Arrays.asList("0.10.0.10", "0.100.1.0"), sorted(actual));
    }

    /**
     * 测试目的：验证段值上限约束，一段为 256 时整串不可能构成合法地址。
     * 测试用例：s = "256256256256"（非法输入等价类：段值超过 255）。
     * 预期结果：空集合。
     */
    @Test
    @DisplayName("段值越界：256256256256 应为空")
    void testSegmentAbove255() {
        assertTrue(solution.restoreIpAddresses("256256256256").isEmpty());
    }

    /**
     * 测试目的：验证长度边界，长度小于 4 时无法分成四段。
     * 测试用例：s = "123"（边界值：长度下界之外）。
     * 预期结果：空集合。
     */
    @Test
    @DisplayName("长度不足：123 应为空")
    void testTooShort() {
        assertTrue(solution.restoreIpAddresses("123").isEmpty());
    }

    /**
     * 测试目的：验证长度边界，长度大于 12 时每段必然超过三位数。
     * 测试用例：s = "1111111111111"（边界值：长度上界之外，13 位）。
     * 预期结果：空集合。
     */
    @Test
    @DisplayName("长度超限：13 位数字应为空")
    void testTooLong() {
        assertTrue(solution.restoreIpAddresses("1111111111111").isEmpty());
    }

    /**
     * 测试目的：验证长度为 12 且每段恰好 255 的边界组合应得到唯一解。
     * 测试用例：s = "255255255255"（边界值：长度上界 12，段值上界 255）。
     * 预期结果：["255.255.255.255"]。
     */
    @Test
    @DisplayName("全上界：255255255255 应得到 255.255.255.255")
    void testAllMax() {
        assertEquals(Collections.singletonList("255.255.255.255"),
                solution.restoreIpAddresses("255255255255"));
    }

    /**
     * 测试目的：验证同一对象重复调用时结果集合不会累加（回归测试）。
     * 测试用例：同一 Solution 实例连续两次调用 restoreIpAddresses("25525511135")。
     * 预期结果：两次返回的地址个数均为 2。
     */
    @Test
    @DisplayName("重复调用：同一对象两次调用结果规模一致")
    void testRepeatedInvocation() {
        int first = solution.restoreIpAddresses("25525511135").size();
        int second = solution.restoreIpAddresses("25525511135").size();
        assertEquals(2, first);
        assertEquals(first, second);
    }

    /**
     * 测试目的：验证每个返回结果都满足四段式与 0~255、无前导零的格式约束。
     * 测试用例：s = "101023"（合法输入，结果集非空）。
     * 预期结果：全部结果通过格式断言。
     */
    @Test
    @DisplayName("格式校验：所有结果均为四段且各段合法")
    void testResultFormat() {
        List<String> actual = solution.restoreIpAddresses("101023");
        assertFalse(actual.isEmpty());
        for (String ip : actual) {
            String[] parts = ip.split("\\.", -1);
            assertEquals(4, parts.length, "段数必须为 4: " + ip);
            for (String part : parts) {
                assertTrue(part.matches("0|[1-9]\\d{0,2}"), "段格式非法: " + ip);
                int value = Integer.parseInt(part);
                assertTrue(value >= 0 && value <= 255, "段值越界: " + ip);
            }
        }
    }
}
