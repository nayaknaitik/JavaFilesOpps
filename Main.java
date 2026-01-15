public class Main {
    int x = 5;

    public static void main(String[] args) {
        Student student1 = new Student("Naitik", "Ghaziabad", 21);
        String s1 = student1.name;
        String s2 = student1.city;
        int s3 = student1.age;
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        Main s4 = new Main();
        System.out.println(s4.x);
    }
}
