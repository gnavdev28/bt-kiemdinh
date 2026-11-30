package com.kiemdinh;

/**
 * Chương trình phân tích mảng số nguyên (có vòng lặp và lệnh rẽ nhánh)
 * dùng cho bài thực hành kiểm thử JUnit (bao phủ lệnh & bao phủ đường đi).
 */
public class NumberAnalyzer {

    /**
     * Đếm số lượng và tính tổng các số nguyên dương chẵn trong mảng.
     *
     * @param numbers mảng số nguyên đầu vào
     * @return "EMPTY" nếu mảng null hoặc rỗng,
     *         "NONE" nếu không có số dương chẵn nào,
     *         hoặc "COUNT=<số lượng>,SUM=<tổng>" nếu tìm thấy
     */
    public static String analyzePositiveEvens(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return "EMPTY";
        }

        int sum = 0;
        int count = 0;

        for (int num : numbers) {
            if (num > 0 && num % 2 == 0) {
                sum += num;
                count++;
            }
        }

        if (count == 0) {
            return "NONE";
        }

        return "COUNT=" + count + ",SUM=" + sum;
    }

    public static void main(String[] args) {
        int[][] samples = {
            {},
            {-4, 1, 3, 5},
            {2, -3, 4, 7, 8}
        };

        for (int i = 0; i < samples.length; i++) {
            System.out.println("Mau " + (i + 1) + ": " + analyzePositiveEvens(samples[i]));
        }
    }
}
