public class L01_Dog {
        String name;
        String breed;
        int age;
        String color;

        public void eat() {
            System.out.println("Dog is eating");
        }

        public void bark() {
            System.out.println("Dog is barking");
        }

        public static void main(String[] args) {
            L01_Dog d = new L01_Dog(); // create object
            d.eat();   // call method
            d.bark();  // call method
        }
    }


