// Interface for multiple inheritance
interface CameraFeature {
    void takePhoto();
}

// Parent Class
class Device {
    public void powerOn() {
        System.out.println("Device is powered ON");
    }

    public void powerOff() {
        System.out.println("Device is powered OFF");
    }
}

// Subclass 1 - Hierarchical Inheritance
class Mobile extends Device implements CameraFeature {
    private String brand;  // Encapsulation

    // Constructor (object initialization)
    public Mobile(String brand) {
        this.brand = brand;
    }

    // Getter (Encapsulation)
    public String getBrand() {
        return brand;
    }

    // Overriding method (Polymorphism)
    @Override
    public void powerOn() {
        System.out.println(brand + " Mobile is starting...");
    }

    // Implementing Interface Method (Multiple Inheritance)
    public void takePhoto() {
        System.out.println(brand + " Mobile is taking a photo 📸");
    }
}

// Subclass 2 - Hierarchical Inheritance
class Laptop extends Device {
    public void openIDE() {
        System.out.println("Opening IntelliJ IDEA on Laptop");
    }
}

// Main class to test everything
public class OOPsDemo {
    public static void main(String[] args) {

        // 🔸 Creating object of Mobile
        Mobile mob = new Mobile("Samsung");
        mob.powerOn();              // Polymorphism (overridden)
        mob.takePhoto();            // Interface method
        System.out.println("Brand: " + mob.getBrand());  // Encapsulation

        // 🔸 Creating object of Laptop
        Laptop lap = new Laptop();
        lap.powerOn();              // Inherited method from Device
        lap.openIDE();              // Own method

        // 🔸 Inheritance & Object usage
        Device dev = new Device();
        dev.powerOn();
        dev.powerOff();
    }
}
