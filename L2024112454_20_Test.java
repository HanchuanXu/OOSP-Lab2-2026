import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 测试用例设计总体原则：
 * 1. 等价类划分：按树的形态划分为单节点、双节点、星形树、链形树、完全二叉树和一般树；
 *    按最小高度树根节点的数量划分为单中心树和双中心树。
 * 2. 边界值分析：覆盖 n=1、n=2、奇数长度链、偶数长度链等边界情况。
 * 3. 结果顺序无关：题目允许按任意顺序返回根节点，因此比较前统一排序。
 * 4. 所有用例均满足“n 个节点、n-1 条边、连通且无环”的合法树约束。
 */
public class L2024112454_20_Test {

    private void assertRoots(int n, int[][] edges, Integer... expected) {
        List<Integer> actual = new Solution20().findMinHeightTrees(n, edges);
        assertNotNull(actual, "返回值不能为 null");

        List<Integer> actualSorted = new ArrayList<Integer>(actual);
        List<Integer> expectedSorted = new ArrayList<Integer>(Arrays.asList(expected));
        Collections.sort(actualSorted);
        Collections.sort(expectedSorted);

        assertEquals(expectedSorted, actualSorted, "最小高度树的根节点集合不正确");
    }

    /**
     * 测试目的：验证只有一个节点的边界情况。
     * 测试用例：n=1，edges=[]，唯一节点 0 就是最小高度树的根。
     */
    @Test
    public void testSingleNode() {
        assertRoots(1, new int[][] {}, 0);
    }

    /**
     * 测试目的：验证只有两个节点的最小树，两个节点都应作为根。
     * 测试用例：n=2，edges=[[0,1]]，期望根节点为 [0,1]。
     */
    @Test
    public void testTwoNodes() {
        assertRoots(2, new int[][] {{0, 1}}, 0, 1);
    }

    /**
     * 测试目的：验证星形树的单中心情况。
     * 测试用例：n=4，edges=[[1,0],[1,2],[1,3]]，中心节点 1 是唯一根。
     */
    @Test
    public void testStarTree() {
        assertRoots(4, new int[][] {{1, 0}, {1, 2}, {1, 3}}, 1);
    }

    /**
     * 测试目的：验证题目示例中的双中心树。
     * 测试用例：n=6，edges=[[3,0],[3,1],[3,2],[3,4],[5,4]]，期望根节点为 [3,4]。
     */
    @Test
    public void testTwoCenterExample() {
        assertRoots(6, new int[][] {{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}}, 3, 4);
    }

    /**
     * 测试目的：验证奇数个节点的链形树只有一个中心。
     * 测试用例：n=5，链 0-1-2-3-4，期望根节点为 [2]。
     */
    @Test
    public void testPathWithOddNodes() {
        assertRoots(5, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}}, 2);
    }

    /**
     * 测试目的：验证偶数个节点的链形树有两个中心。
     * 测试用例：n=6，链 0-1-2-3-4-5，期望根节点为 [2,3]。
     */
    @Test
    public void testPathWithEvenNodes() {
        assertRoots(6, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5}}, 2, 3);
    }

    /**
     * 测试目的：验证完全二叉树的单中心情况。
     * 测试用例：n=7，边为 [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]]，根节点 0 的树高最小。
     */
    @Test
    public void testCompleteBinaryTree() {
        assertRoots(7, new int[][] {
                {0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}
        }, 0);
    }

    /**
     * 测试目的：验证较长链形树的规模和双中心结果。
     * 测试用例：n=10，链 0-1-2-3-4-5-6-7-8-9，期望根节点为 [4,5]。
     */
    @Test
    public void testLongPath() {
        assertRoots(10, new int[][] {
                {0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5},
                {5, 6}, {6, 7}, {7, 8}, {8, 9}
        }, 4, 5);
    }

    /**
     * 测试目的：验证一般树在分支结构下的双中心情况。
     * 测试用例：n=8，边为
     * [[0,1],[0,2],[0,3],[1,4],[1,5],[2,6],[6,7]]，期望根节点为 [0,2]。
     */
    @Test
    public void testGeneralTree() {
        assertRoots(8, new int[][] {
                {0, 1}, {0, 2}, {0, 3}, {1, 4}, {1, 5}, {2, 6}, {6, 7}
        }, 0, 2);
    }
}
