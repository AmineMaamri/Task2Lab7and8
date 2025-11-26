package animals;

public class Blowfish extends Fish implements AnimalBehavior, AnimalMove {

    private boolean poisonous;

    public Blowfish() {
        super();
        this.poisonous = true;
    }

    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }

    public Blowfish(String name, boolean poisonous) {
        super(name);
        this.poisonous = poisonous;
    }

    public void inflate() {
        System.out.println(name + " is inflating");
    }

    @Override
    public void eat() {
        System.out.println("blowfish eats small fish");
    }

    @Override
    public String getVoice() {
        return "Silent fish";
    }

    @Override
    public void sleep() {
        System.out.println(name + " the blowfish is sleeping");
    }

    @Override
    public void move() {
        System.out.println(name + " the blowfish swims");
    }

    public boolean isPoisonous() {
        return poisonous;
    }

    public void setPoisonous(boolean poisonous) {
        this.poisonous = poisonous;
    }

    @Override
    public String toString() {
        return super.toString() + ", poisonous=" + poisonous;
    }
}
