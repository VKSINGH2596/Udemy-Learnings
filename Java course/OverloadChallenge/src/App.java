public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        int inch = 10;
        int feet = 5;
        System.out.println(inch + " Inches = " + convertToCentimeters(inch) + " cms");
        System.out.println(feet + " Feet, " + 10 + " Inches = " + convertToCentimeters(feet, inch) + " cms");
    }

    public static double convertToCentimeters (int heightInInches) {
        double inCM = heightInInches * 2.54;
        return inCM;
    }

    public static double convertToCentimeters (int heightInFeet, int heightInInches) {
        return convertToCentimeters((heightInFeet * 12) + heightInInches);
    }
}
