public class Person {
    String first;
    String last;
    private int age;

    public Person(String first, String last, int age) {
        this.first = first;
        this.last = last;
        this.age = age;
    }

    public boolean isAdult() {
        return age >= 18;
    }

}
