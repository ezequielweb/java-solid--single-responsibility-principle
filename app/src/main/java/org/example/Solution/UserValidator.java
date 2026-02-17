package org.example.Solution;

import java.util.regex.Pattern;

public class UserValidator {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    
    public void validate(User user) {
        if (user.getName() == null || user.getName().isEmpty()) {
            throw new IllegalArgumentException("Preencha o campo nome.");
        }

        if (user.getEmail() == null) {
            throw new IllegalArgumentException("Preencha o campo e-mail.");
        }

        if (!EMAIL_PATTERN.matcher(user.getEmail()).matches()) {
            throw new IllegalArgumentException("O e-mail eh invalido.");
        }

        if (user.getPassword() == null) {
            throw new IllegalArgumentException("Preencha o campo senha.");
        }

        if (user.getPassword().length() < 8) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 8 caracteres.");
        }

        System.out.println("Validacao do usuario " + user.getName() + " (" + user.getEmail() + ") foi bem-sucedida.");
    }
}
