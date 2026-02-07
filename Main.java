// Q05 Main class to test expressions
class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        // Expression 1: (3 * 4 + 5 * 7)^2
        int part1 = calc.add(calc.multiply(3, 4), calc.multiply(5, 7));
        int result1 = calc.square(part1);
        System.out.println("Result of (3*4 + 5*7)^2 = " + result1);
        
        // Expression 2: (4+7)^2 + (8+3)^2
        int square1 = calc.square(calc.add(4, 7));
        int square2 = calc.square(calc.add(8, 3));
        int result2 = calc.add(square1, square2);
        System.out.println("Result of (4+7)^2 + (8+3)^2 = " + result2);
    }
}