public class Student2 {
    String name;
    int cnnum;
    int prevrd;
    int currmr;
    String type;
    int bill;

    public Student2(String name, int cnnum, int prevrd, int currmr, String type) {
        this.name = name;
        this.cnnum = cnnum;
        this.prevrd = prevrd;
        this.currmr = currmr;
        this.type = type;
        this.bill = (currmr - prevrd) * 10;
    }

    public static void main(String[] args) {
        Student2 s1 = new Student2("Naitik", 10, 10, 20, "Domestic");
        System.out.println(s1.bill);

    }
}
