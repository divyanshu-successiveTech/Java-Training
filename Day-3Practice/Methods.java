public class Methods {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    void print() {
        System.out.println("AAAAA");
    }

    void print(String name) {
        System.out.println(name);
    }

    void changePrimitive(int x) {
        x = x + 10;
        System.out.println("Inside method value of x = " + x);
    }

    void changeObject(Person p) {
        p.age = p.age + 1;
    }

    public static void main(String[] args) {
        Methods obj = new Methods();

        int sum1 = obj.add(5, 7);
        double sum2 = obj.add(2.5, 3.5);
        System.out.println("Sum1: in int " + sum1);
        System.out.println("Sum2: in double " + sum2);

        obj.print();
        obj.print("XYZ");

        int x = 10;
        System.out.println("Before method: x = " + x);
        obj.changePrimitive(x);
        System.out.println("After method: x = " + x);

        Person person = new Person();
        person.age = 20;
        System.out.println("Before method: age = " + person.age);
        obj.changeObject(person);
        System.out.println("After method: age = " + person.age);
    }
}

class Person {
    int age;
}
