package animals;

public class Mammal extends Animal {

    protected String furColor;

    public Mammal() {
        super();
        this.furColor = "Brown";
    }

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    public Mammal(String name) {
        super(name);
        this.furColor = "Brown";
    }

    public void walk() {
        System.out.println("the mammal is walking");
    }

    @Override
    public void eat() {
        System.out.println("mammal eats food");
    }

    @Override
    public String getVoice() {
        return "mammal sound";
    }

    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    @Override
    public String toString() {
        return super.toString() + ", furColor='" + furColor + "'";
    }
}
