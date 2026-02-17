package org.example.Solution;

public class EmailNotifier {
    public void send(Email email) {
        System.out.println("Enviou o email para o destinatario: " + email.getRecipient());
    }
}
