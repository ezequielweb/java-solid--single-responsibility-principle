package org.example.Solution;

public class UserManager {
    private UserValidator userValidator;
    private UserRepository userRepository;
    private EmailNotifier emailNotifier;

    public UserManager() {
        this.userValidator = new UserValidator();
        this.userRepository = new UserRepository();
        this.emailNotifier = new EmailNotifier();
    }
    
    public void create(User user) {
        this.userValidator.validate(user);
        this.userRepository.save(user);

        Email email = new Email(user.getEmail(), "Bem-vindo!", "Obrigado por se cadastrar!");
        this.emailNotifier.send(email);

        
    }
}
