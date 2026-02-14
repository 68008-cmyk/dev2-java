/**
 * Represents a dog inside the program
 * @author Wassila Sekkout
 */
public class Dog {
    String name;
    int weight;
    boolean hungry=false;
    void bark() {
        if (weight > 30) {
            System.out.println(this.name + " a dit: Wouf !");
        } else if (weight < 10) {
            System.out.println(this.name + " a dit: Yip Yip !");
        } else {
            System.out.println(this.name + " a dit: Wouf !");
        }
    }
    void run() {
        if (!hungry) {
            System.out.println(name + " court comme un fou !");
            hungry = true;
        } else {
            System.out.println(name + " a trop faim pour courir !");
        }
    }
    void eat(){
                System.out.println(name + " a faim !");
                hungry=false;
    }
        Dog(String name, int weight) {
        this.name=name;
        this.weight=weight;
    }

}
