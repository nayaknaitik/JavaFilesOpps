public class Person {
    protected String name;
    protected int age;
    public String address;
    String phoneNumber;

    public void setter(String n, String phoneNumber) {
        n = name;
        this.phoneNumber = phoneNumber;
    }

    public void getter() {
        System.out.println("Name: " + name);
        System.out.println("Phone Number: " + phoneNumber);
    }

    static class Employee extends Person {
        public void display() {
            System.out.println("Age: " + age);
            System.out.println("Address: " + address);
            System.out.println("Name: " + name);
            System.out.println("Phone Number: " + phoneNumber);
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setter("Naitik", "1234567890");
        emp.age = 25;
        emp.address = "123 Main St";
        emp.display();
        emp.setter("Naitik Nayak", "0987654321");
        emp.display();
    }
}
