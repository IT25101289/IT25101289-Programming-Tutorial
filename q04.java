public class q04 {
    public static void main(String[] args) {
        // Figure 1: Right-angled triangle
        System.out.println("Figure 1:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Blank line between figures
        System.out.println();
        
        // Figure 2: Rectangle
        System.out.println("Figure 2:");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 7; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}