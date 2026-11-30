package com.kiemdinh;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Ca kiểm thử JUnit 5 cho phương thức {@link NumberAnalyzer#analyzePositiveEvens(int[])}
 * nhằm đạt 100% bao phủ lệnh (Statement Coverage) - giải quyết Issue #1.
 */
class NumberAnalyzerStatementTest {

    @Test
    void testEmptyArray_ReturnsEmpty() {
        // Phủ lệnh: if (numbers == null || numbers.length == 0) -> return "EMPTY"
        assertEquals("EMPTY", NumberAnalyzer.analyzePositiveEvens(new int[]{}));
    }

    @Test
    void testNoPositiveEven_ReturnsNone() {
        // Phủ lệnh: khởi tạo sum/count, vòng lặp for, if (count == 0) -> return "NONE"
        assertEquals("NONE", NumberAnalyzer.analyzePositiveEvens(new int[]{-2, 3}));
    }

    @Test
    void testHasPositiveEvens_ReturnsCountAndSum() {
        // Phủ lệnh: nhánh true của if (num > 0 && num % 2 == 0) (sum += num; count++)
        // và lệnh return "COUNT=" + count + ",SUM=" + sum
        assertEquals("COUNT=2,SUM=6", NumberAnalyzer.analyzePositiveEvens(new int[]{2, 4}));
    }
}
