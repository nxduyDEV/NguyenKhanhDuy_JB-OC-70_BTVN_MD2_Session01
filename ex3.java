public class ex3 {
    public static void main(String[] args) {
        // Phần test tự động
        int[][] testCases = {
            {1, 2, 1, 3},    // Test 1
            {-1, 4, 2, 5},   // Test 2
            {3, 7, -2, 9},   // Test 3
            {5, 8, 3, 8},    // Test 4
            {2, 6, 1, 6}     // Test 5
        };
        
        System.out.println("Test Cases:");
        for (int i = 0; i < testCases.length; i++) {
            int a = testCases[i][0];
            int b = testCases[i][1];
            int c = testCases[i][2];
            int d = testCases[i][3];
            
            int tuSo = a * d + b * c;
            int mauSo = b * d;
            
            System.out.println("Test case " + (i + 1));
            System.out.println("Tử 1 (a): " + a);
            System.out.println("Mẫu 1 (b): " + b);
            System.out.println("Tử 2 (c): " + c);
            System.out.println("Mẫu 2 (d): " + d);
            System.out.println("Kết quả: " + tuSo + "/" + mauSo);
            System.out.println();
        }
        

    }
}
