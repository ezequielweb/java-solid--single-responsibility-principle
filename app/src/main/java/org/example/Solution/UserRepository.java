package org.example.Solution;

public class UserRepository {
    public void save(User user) {
        System.out.println("Salvou o usuario: " + user.getName() + " (" + user.getEmail() + ")");
    }
}
