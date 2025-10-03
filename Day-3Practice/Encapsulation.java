public class Encapsulation {
    public static void main(String[] args) {
        Person p1 = new Person();



        p1.setName("ABCD");
        p1.setAge(25);
        p1.setEmail("abcd@example.com");

        p1.setPhoneNumber("9876543210");


        System.out.println("Name: " + p1.getName());
        System.out.println("Age: " + p1.getAge());


        System.out.println("Email: " + p1.getEmail());
        System.out.println("Phone: " + p1.getPhoneNumber());

        System.out.println();

        p1.displayDetails();

        p1.setAge(-10);    

        p1.setEmail("invalid");  
        System.out.println();


        System.out.println("Wrong change");
        p1.displayDetails(); 
    }
}

class Person {
    private String name;
    private int age;
    private String email;
    private String phoneNumber;

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int newAge) {
        if (newAge > 0) {
            age = newAge;
        } else {
            System.out.println("Invalid age");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String newEmail) {
        if (newEmail.contains("@")) {
            email = newEmail;
        } else {
            System.out.println("Invalid email format");
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String newPhoneNumber) {
        phoneNumber = newPhoneNumber;
    }

    public void displayDetails() {
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Email:" + email);
        System.out.println("Phone:" + phoneNumber);
    }
}
