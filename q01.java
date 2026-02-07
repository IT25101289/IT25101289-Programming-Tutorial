public class q01 {
    public static void main(String[] args) {
        // a) Declare variables
        int miles, yards;
        double kilometers;
        
        // b) Initialize with marathon distance
        miles = 26;
        yards = 385;
        
        // c) & d) Calculate kilometers (1 mile = 1.609 km, 1760 yards = 1 mile)
        kilometers = (miles + yards / 1760.0) * 1.609;
        
        // Display result
        System.out.println("Marathon distance in kilometers: " + kilometers);
    }
}