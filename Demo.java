// Q03 Demo.java (must be in separate file or as inner class)
class Demo {
    public static void main(String[] args) {
        // Create object of EvenOddNumber
        EvenOddNumber checker = new EvenOddNumber();
        
        // Test numbers
        int[] numbers = {4, 7, 10, 15, 22};
        
        // Check and display results
        for (int num : numbers) {
            boolean isEven = checker.findEvenOrOdd(num);
            System.out.println(num + " is " + (isEven ? "even" : "odd"));
        }
    }
}