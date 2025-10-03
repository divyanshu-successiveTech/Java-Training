public class Oops {

    String name;
    int age;
    static String type = "Human";

    Oops() {
        name = "Unknown";
        age = 0;
    }

    Oops(String personName, int personAge) {
        name = personName;
        age = personAge;
    }

    void intro() {
        System.out.println("The name is " + name + " and the age is " + age);
    }

    static void showType() {
        System.out.println("Type: " + type);
    }

    public static void main(String[] args) {
        Oops person1 = new Oops();
        Oops person2 = new Oops("Alice", 25);
        Oops person3 = new Oops("Bob", 30);

        person1.intro();
        person2.intro();
        person3.intro();

        Oops.showType();
    }
}
