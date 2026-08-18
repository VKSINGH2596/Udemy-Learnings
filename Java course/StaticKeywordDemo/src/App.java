class Mobile {
    String brand;
    int price;
    static String name;

    public void show() {
        System.out.println(brand + " : " + price + " : " + name);
    }

    public static void show1() {
        System.out.println("This is a static method which has Static variable: " + name);
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        Mobile.name = "SmartPhone";     // Setting the Static variable
        obj1.price = 1500;

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        // Mobile.name = "SmartPhone";         // This is redundant as the variable is shared among all classes
        obj2.price = 1000;

        obj1.show();
        obj2.show();
    }
}
