package org.example.Solution;

import java.util.ArrayList;

public class SolutionVersion {
    
    public static void run() {        
        System.out.println("Executando solucao do desafio...");

        UserManager userManager = new UserManager();

        System.out.println("\nCriando usuario 1...");
        User user1 = new User("Joao Silva", "joao@email.com", "senha123");
        userManager.create(user1);
        
        System.out.println("\nCriando usuario 2...");
        User user2 = new User("Jose Silva", "jose@email.com", "senhaabc");
        userManager.create(user2);
        
        ArrayList<User> users = new ArrayList<User>();
        users.add(user1);
        users.add(user2);

        UserReportGenerator reportGenerator = new UserReportGenerator();
        reportGenerator.generate(users);
    }
}
