package com.kiemdinh;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Ca kiểm thử JUnit 5 cho phương thức {@link NumberAnalyzer#analyzePositiveEvens(int[])}
 * nhằm bao phủ tất cả các đường đi khả thi (Path Coverage) - giải quyết Issue #2.
 *
 * <p>Các đường đi khả thi (với số lần lặp 0, 1, >=2):
 * <ul>
 *   <li>P1: numbers == null -> return "EMPTY"</li>
 *   <li>P2: numbers.length == 0 -> return "EMPTY"</li>
 *   <li>P3: 1 phần tử, nhánh if (num > 0 && num % 2 == 0) ĐÚNG -> count != 0 -> return "COUNT=1,SUM=4"</li>
 *   <li>P4: 1 phần tử, num <= 0 (nhánh if SAI tại vế 1) -> count == 0 -> return "NONE"</li>
 *   <li>P5: 1 phần tử, num > 0 nhưng lẻ (nhánh if SAI tại vế 2) -> count == 0 -> return "NONE"</li>
 *   <li>P6: >=2 phần tử, lặp ĐÚNG -> ĐÚNG -> return "COUNT=2,SUM=8"</li>
 *   <li>P7: >=2 phần tử, lặp ĐÚNG -> SAI -> return "COUNT=1,SUM=2"</li>
 *   <li>P8: >=2 phần tử, lặp SAI -> ĐÚNG -> return "COUNT=1,SUM=8"</li>
 *   <li>P9: >=2 phần tử, lặp SAI -> SAI -> return "NONE"</li>
 * </ul>
 *
 * <p>Đường đi bất khả thi (Infeasible path): đã đi vào thân if (sum += num; count++) ít nhất 1 lần
 * nhưng sau vòng lặp lại rẽ nhánh if (count == 0) ĐÚNG (không thể xảy ra vì count >= 1).
 */
class NumberAnalyzerPathTest {

    @Test
    void testPath1_NullInput() {
        assertEquals("EMPTY", NumberAnalyzer.analyzePositiveEvens(null));
    }

    @Test
    void testPath2_EmptyArray() {
        assertEquals("EMPTY", NumberAnalyzer.analyzePositiveEvens(new int[]{}));
    }

    @Test
    void testPath3_SingleLoop_PositiveEven() {
        assertEquals("COUNT=1,SUM=4", NumberAnalyzer.analyzePositiveEvens(new int[]{4}));
    }

    @Test
    void testPath4_SingleLoop_NonPositive() {
        assertEquals("NONE", NumberAnalyzer.analyzePositiveEvens(new int[]{-2}));
    }

    @Test
    void testPath5_SingleLoop_PositiveOdd() {
        assertEquals("NONE", NumberAnalyzer.analyzePositiveEvens(new int[]{3}));
    }

    @Test
    void testPath6_MultiLoop_TrueThenTrue() {
        assertEquals("COUNT=2,SUM=8", NumberAnalyzer.analyzePositiveEvens(new int[]{2, 6}));
    }

    @Test
    void testPath7_MultiLoop_TrueThenFalse() {
        assertEquals("COUNT=1,SUM=2", NumberAnalyzer.analyzePositiveEvens(new int[]{2, 3}));
    }

    @Test
    void testPath8_MultiLoop_FalseThenTrue() {
        assertEquals("COUNT=1,SUM=8", NumberAnalyzer.analyzePositiveEvens(new int[]{-4, 8}));
    }

    @Test
    void testPath9_MultiLoop_FalseThenFalse() {
        assertEquals("NONE", NumberAnalyzer.analyzePositiveEvens(new int[]{-4, 5}));
    }
}
