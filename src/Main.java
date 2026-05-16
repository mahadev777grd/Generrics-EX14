public class Main {
    public static void main(String[] args) {


        HomeAnimal<Dog> homeDog = new HomeAnimal<>(new Dog("Ron"));
        homeDog.showType();
        homeDog.sleepOnTheCouch();
        homeDog.getAnimal().run();
        homeDog.getAnimal().speak();


        HomeAnimal<Cat> homeCat = new HomeAnimal<>(new Cat("Max"));
        homeCat.showType();
        homeCat.sleepOnTheCouch();
        homeCat.getAnimal().run();
        homeCat.getAnimal().speak();


    }
}