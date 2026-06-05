public class User {
    private String name;
    private int age;
    private String role;
    private String password;

    public User(String name, int age, String role, String password) {
        this.name = name;
        this.age = age;
        this.role = role;
        this.password = password;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getRole() { return role; }
    public String getPassword() { return password; }
}