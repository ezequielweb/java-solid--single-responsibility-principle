package org.example.Wrong;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * VERSAO ERRADA - VIOLA o Single Responsibility Principle!
 * 
 * A classe UserManager tem MULTIPLAS responsabilidades:
 * 1. Validacao de dados do usuario
 * 2. Persistencia de dados (salvar em arquivo)
 * 3. Envio de notificacoes por email
 * 4. Geracao de relatorios
 * 
 * PROBLEMA: Esta classe tem MUITAS responsabilidades diferentes!
 */
public class WrongVersion {
    
    public static void run() {
        UserManager userManager = new UserManager();
        
        try {
            System.out.println("=== EXECUTANDO VERSAO ERRADA (viola SRP) ===\n");
            
            // Criar e salvar usuario
            userManager.createUser("Joao Silva", "joao@email.com", "senha123");
            userManager.createUser("Maria Santos", "maria@email.com", "senha456");
            
            // Gerar relatorio
            System.out.println("\n=== RELATORIO DE USUARIOS ===");
            System.out.println(userManager.generateUserReport());
            
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
    
    /**
     * PROBLEMA: Esta classe tem MUITAS responsabilidades!
     * Ela faz validacao, persistencia, notificacao E geracao de relatorios.
     */
    static class UserManager {
        private List<User> users = new ArrayList<>();
        
        public void createUser(String name, String email, String password) throws Exception {
            // Responsabilidade 1: VALIDACAO
            if (name == null || name.trim().isEmpty()) {
                throw new Exception("Nome nao pode ser vazio");
            }
            
            if (email == null || !email.contains("@")) {
                throw new Exception("Email invalido");
            }
            
            if (password == null || password.length() < 6) {
                throw new Exception("Senha deve ter no minimo 6 caracteres");
            }
            
            User user = new User(name, email, password);
            users.add(user);
            
            // Responsabilidade 2: PERSISTENCIA
            saveToFile(user);
            
            // Responsabilidade 3: NOTIFICACAO
            sendWelcomeEmail(user);
            
            System.out.println("[OK] Usuario criado: " + name);
        }
        
        // Responsabilidade 2: PERSISTENCIA DE DADOS
        private void saveToFile(User user) {
            try {
                FileWriter writer = new FileWriter("users.txt", true);
                writer.write(user.getName() + "," + user.getEmail() + "\n");
                writer.close();
                System.out.println("  -> Salvo em arquivo");
            } catch (IOException e) {
                System.err.println("  [ERRO] Erro ao salvar: " + e.getMessage());
            }
        }
        
        // Responsabilidade 3: ENVIO DE NOTIFICACOES
        private void sendWelcomeEmail(User user) {
            // Simulacao de envio de email
            System.out.println("  -> Email enviado para: " + user.getEmail());
            System.out.println("     Assunto: Bem-vindo!");
            System.out.println("     Mensagem: Ola " + user.getName() + ", seja bem-vindo!");
        }
        
        // Responsabilidade 4: GERACAO DE RELATORIOS
        public String generateUserReport() {
            StringBuilder report = new StringBuilder();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            
            report.append("Relatorio gerado em: ")
                  .append(LocalDateTime.now().format(formatter))
                  .append("\n");
            report.append("Total de usuarios: ").append(users.size()).append("\n\n");
            
            for (int i = 0; i < users.size(); i++) {
                User user = users.get(i);
                report.append((i + 1)).append(". ")
                      .append(user.getName())
                      .append(" (").append(user.getEmail()).append(")")
                      .append("\n");
            }
            
            return report.toString();
        }
    }
    
    static class User {
        private String name;
        private String email;
        private String password;
        
        public User(String name, String email, String password) {
            this.name = name;
            this.email = email;
            this.password = password;
        }
        
        public String getName() {
            return name;
        }
        
        public String getEmail() {
            return email;
        }
        
        public String getPassword() {
            return password;
        }
    }
}
