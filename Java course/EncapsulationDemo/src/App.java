class Human {
    private int age;
    private String name;

    public Human() {        // Default Constructor
        age = 30;
        name = "Vaibhav";
    }

    public Human(int age, String name) {        // Parameterized Constructor
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int newAge) {
        age = newAge;
    }

    public void setName(String newName) {
        name = newName;
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        Human me = new Human();        // This also calls the default constructor
        // obj.age = 30;     // This is not visible
        // obj.name = "Vaibhav";    // This is not visible

        System.out.println(me.getName() + " is " + me.getAge() + " years old.");
        me.setAge(me.getAge() + 1);

        System.out.println(me.getName() + " next year will be " + me.getAge() + " years old.");

        Human friend = new Human(30, "Akshay");     // This calls the Parameterized Constructor

        System.out.println(friend.getName() + " who is " + friend.getAge() + " years old is " + me.getName() + "'s friend");
    }
}
