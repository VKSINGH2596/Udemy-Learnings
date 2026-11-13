public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("The following is a type casting exmaple:");
        int a = 200;
        byte b = (byte) a;
        System.out.println("Value of b: " + b);

        int x = 4;
        int y = 8;
        System.out.println(x < y);
        System.out.println(a < b);
        boolean result = x < y && a < b;
        System.out.println(result);
        System.out.println(!result);
    }
}
