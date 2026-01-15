public class Peri {
    int length;
    int breadth;
    int area;
    int perimeter;

    public void getPerimeter() {
        perimeter = 2 * (length + breadth);
    }
    public void getArea() {
        area = length * breadth;
    }
    public void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }

    class Circle extends Peri {
        double radius;
        double area;
        double circumference;

        public void getArea() {
            area = Math.PI * radius * radius;
        }
        public void getCircumference() {
            circumference = 2 * Math.PI * radius;
        }
    }
    public static void main(String[] args) {
        Peri p = new Peri();
        p.length = 5;
        p.breadth = 10;
        p.getArea();
        p.getPerimeter();
        p.display();
        Circle c = p.new Circle();
        c.radius = 7;
        c.getArea();
        c.getCircumference();
        System.out.println("Circle Area: " + c.area);
    }
}
