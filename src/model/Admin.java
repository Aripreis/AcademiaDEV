package model;

public class Admin extends User {

    public Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public String toString() {
        return String.format("[Admin] %s (%s)", getName(), getEmail());
    }
}
