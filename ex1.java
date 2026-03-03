public class ex1 {
    public static void main(String[] args) {
        // Phần test tự động
        double[] testRadius = {1, 3, 5, 0, 10};
        
        System.out.println("Test Cases:");
        for (int i = 0; i < testRadius.length; i++) {
            double radius = testRadius[i];
            double area = Math.PI * radius * radius;
            
            // Làm tròn 2 chữ số thập phân
            area = Math.round(area * 100.0) / 100.0;
            
            System.out.println("Test case " + (i + 1));
            System.out.println("bán kính : " + (int) radius);
            
            if (area == (int) area) {
                System.out.println("Dien tích : " + (int) area);
            } else {
                System.out.println("Dien tích : " + area);
            }
            System.out.println();
        }
    }
}
