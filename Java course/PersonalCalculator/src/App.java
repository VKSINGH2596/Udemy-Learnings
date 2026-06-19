import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to your Personal Calculator, use from the below available features:");
        menu();
    }

    public static void menu () {
        List<String> contents = new ArrayList<>();
        List<
        contents.add("Addition");
        contents.add("Subtraction");
        contents.add("Multiplication");
        contents.add("Division");
        contents.add("Percentage");

        Scanner sc = new Scanner(System.in);
        
        int i = 1;
        for (String content : contents) {
            System.out.println(content + " - " + i);
            i++;
        }

        System.out.println("\nAdd new formula (y): ");
        String option = sc.next();
        while (option.toLowerCase().equals("y")) {
            addFeature(contents);
        }
    }

    public static void addFeature (List<String> menuList) {

    }

}
