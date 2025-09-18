package Users;

public class customer {
    static int count=0;
    int id;
    public String name;
    public int pass;
    int age;

    public customer(String name, int pass, int age) {
        this.id = ++count;
        this.name = name;
        this.pass = pass;
        this.age = age;
    }
}
