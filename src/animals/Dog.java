package animals;

public class Dog extends Mammal implements AnimalBehavior, AnimalMove {

    private String breed;

    public Dog() {
        super();
        this.breed = "Unknown";
    }

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    public void play() {
        System.out.println(name + " is playing");
    }

    @Override
    public void eat() {
        System.out.println("dog eats dog food");
    }

    @Override
    public String getVoice() {
        return "woof woof";
    }

    @Override
    public void sleep() {
        System.out.println(name + " the dog is sleeping");
    }

    @Override
    public void move() {
        System.out.println(name + " the dog runs");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return super.toString() + ", breed='" + breed + "'";
    }
}
