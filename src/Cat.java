public class Cat extends Animal implements Run, Speak {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println(name + " the cat is running!");
    }

    @Override
    public void speak() {
        System.out.println(name + " says: Meow!");
    }
}
