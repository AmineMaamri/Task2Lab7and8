package animals;

public class Bird extends Animal {

    protected String featherColor;

    public Bird() {
        super();
        this.featherColor = "White";
    }

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name) {
        super(name);
        this.featherColor = "White";
    }

    public void fly() {
        System.out.println("the bird is flying");
    }

    @Override
    public void eat() {
        System.out.println("bird eats seeds");
    }

    @Override
    public String getVoice() {
        return "Bird sound";
    }

    public String getFeatherColor() {
        return featherColor;
    }

    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
    }

    @Override
    public String toString() {
        return super.toString() + ", featherColor='" + featherColor + "'";
    }
}
