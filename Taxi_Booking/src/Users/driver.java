package Users;

public class driver {
    static int count=0;
    int id;
    public String name;
    public int pass;
    int age;
    public boolean rest;
    public char location;
    public int totalEarnings;
    public int totalTrip;
    public driver(String name, int pass, int age,char location) {
        this.id = ++count;
        this.name = name;
        this.pass = pass;
        this.age = age;
        this.rest = false;
        this.location = location;
        this.totalEarnings = 0;
        this.totalTrip = 0;
    }
}
