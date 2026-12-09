// Practical 13: Use of 'this' and 'super' Keywords

class Parent {
    String role = "Parent Class";

    Parent(String msg) {
        System.out.println("Parent constructor: " + msg);
    }

    void show() {
        System.out.println("Inside Parent show()");
    }
}

class Child extends Parent {
    String role = "Child Class";

    Child() {
        this("Default Child"); // 'this()' calls another constructor in same class
    }

    Child(String role) {
        super("Called from Child"); // 'super()' calls parent constructor
        this.role = role;           // 'this.role' refers to current class variable
    }

    void display() {
        System.out.println("this.role  = " + this.role);
        System.out.println("super.role = " + super.role); // 'super' accesses parent variable
        super.show();                                     // 'super' calls parent method
    }
}

public class P13_ThisAndSuperKeywords {
    public static void main(String[] args) {
        Child c = new Child("Custom Child");
        c.display();
    }
}
