public class PacMan {

    Integer age;
    String name;

    PacMan() {}

    PacMan(Integer age, String name) {
        this.age = (age == null ? 0 : age);
        this.name = (name == null ? "" : name);
    }

    public void birthday() {
        this.age++;
    }

    @Override
    public String toString() {
        String safeName = (name == null ? "" : name);
        return "I am a PacMan named " + safeName + " and I am " + age + " years old.";
    }
}
