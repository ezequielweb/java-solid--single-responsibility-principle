# S - Single Responsibility Principle (Princípio da Responsabilidade Única)

## O que é?

O **Single Responsibility Principle** estabelece que uma classe deve ter **apenas uma razão para mudar**, ou seja, deve ter **apenas uma responsabilidade** ou função bem definida.

> "Uma classe deve ter um, e somente um, motivo para mudar." - Robert C. Martin

## Por que é importante?

- **Manutenibilidade**: Código mais fácil de entender e modificar
- **Testabilidade**: Classes com responsabilidade única são mais fáceis de testar
- **Reutilização**: Componentes focados podem ser reutilizados em diferentes contextos
- **Redução de acoplamento**: Menos dependências entre classes

## 🎯 O Desafio

O código em [WrongVersion.java](app/src/main/java/org/example/Wrong/WrongVersion.java) **VIOLA o Single Responsibility Principle**.

A classe `UserManager` tem **4 responsabilidades diferentes**:

1. **Validação** de dados do usuário
2. **Persistência** de dados (salvar em arquivo)
3. **Notificação** por email
4. **Geração** de relatórios

### Seu Objetivo

Implementar a solução em [SolutionVersion.java](app/src/main/java/org/example/Solution/SolutionVersion.java) seguindo o SRP, onde cada classe tenha **apenas uma responsabilidade**.

## 🚀 Como Executar

```bash
# Compilar o projeto
gradlew.bat build

# Executar (por padrão roda a versão errada)
gradlew.bat run
```

## 📝 Como Resolver o Desafio

### Passo 1: Entenda o problema

Execute a versão errada:
```bash
gradlew.bat run
```

Observe que a classe `UserManager` faz TUDO ao mesmo tempo.

### Passo 2: Implemente a solução

1. Crie um arquivo SolutionVersion.java
2. Crie as classes necessárias para separar as responsabilidades:
   - `UserValidator` - validação de dados
   - `UserRepository` - persistência em arquivo
   - `EmailNotifier` - envio de emails
   - `UserReportGenerator` - geração de relatórios
   - `UserManager` - coordena as outras classes
   - `User` - modelo de dados

### Passo 3: Ative sua solução

No arquivo [App.java](app/src/main/java/org/example/App.java), faça:

```java
public static void main(String[] args) {
    // VERSAO ERRADA - Comente esta linha
    // WrongVersion.run();
    
    // VERSAO CORRETA - Descomente esta linha
    SolutionVersion.run();
}
```

### Passo 4: Execute e teste

```bash
gradlew.bat run      sua solução

```bash
gradlew.bat run      # Ver sua solução funcionando

```java
// Responsabilidade 1: VALIDAÇÃO
class UserValidator {
    public void validate(String name, String email, String password) throws Exception {
        // Apenas validação aqui
    }
}

// Responsabilidade 2: PERSISTÊNCIA
class UserRepository {
    public void save(User user) {
        // Apenas salvar em arquivo
    }
}

// Responsabilidade 3: NOTIFICAÇÃO
class EmailNotifier {
    public void sendWelcomeEmail(User user) {
        // Apenas enviar email
    }
}

// Responsabilidade 4: RELATÓRIOS
class UserReportGenerator {
    public String generate(List<User> users) {
        // Apenas gerar relatório
    }
}

// COORDENADOR - agora com responsabilidade única!
class UserManager {
    private UserValidator validator;
    private UserRepository repository;
    private EmailNotifier notifier;
    private UserReportGenerator reportGenerator;
    private List<User> users;
    
    public void createUser(String name, String email, String password) throws Exception {
        validator.validate(name, email, password);
        User user = new User(name, email, password);
        users.add(user);
        repository.save(user);
        notifier.sendWelcomeEmail(user);
    }
    
    public String generateUserReport() {
        return reportGenerator.generate(users);
    }
}
```

## 📂 Estrutura do Projeto

```
app/src/main/java/org/example/
├── App.java              # Main - chama WrongVersion ou SolutionVersion
├── Wrong/WrongVersion.java     # ❌ Código que VIOLA o SRP (não modificar)
└── Solution/SolutionVersion.java  # ✅ Sua implementação aplicando SRP
```

## ✅ Benefícios da Refatoração

Após aplicar o SRP, você terá:

- ✅ Código mais organizado e legível
- ✅ Classes menores e mais focadas
- ✅ Facilidade para adicionar novos tipos de validação, persistência ou notificação
- ✅ Testes mais simples e isolados (pode testar cada classe separadamente)
- ✅ Menor impacto de mudanças (alterar email não afeta validação)

## Melhor separação de responsabilidades
- ✅ Menor impacto de mudanças (alterar email não afeta validação)

## 💡 Dicas Adicionais
- [SOLID Principles - Wikipedia](https://en.wikipedia.org/wiki/SOLID)
- [Clean Architecture - Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Single Responsibility Principle Explained](https://stackify.com/solid-design-principles/)

---

**Boa sorte! 🚀**

## Dicas Adicionais

- Cada classe deve ter apenas **uma razão para mudar**
- Use injeção de dependências no `UserManager`
- Considere criar interfaces para facilitar extensões futuras
- Pense em como cada responsabilidade pode evoluir independentemente

##