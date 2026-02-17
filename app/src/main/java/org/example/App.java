package org.example;

// import org.example.Solution.SolutionVersion;
import org.example.Wrong.WrongVersion;

/**
 * DESAFIO: Single Responsibility Principle
 * 
 * Para resolver:
 * 1. Implemente a solucao em SolutionVersion
 * 2. Comente a linha que chama WrongVersion
 * 3. Descomente a linha que chama SolutionVersion
 */
public class App {
    public static void main(String[] args) {
        // VERSAO ERRADA - Descomente para ver o problema
        WrongVersion.run();
        
        // VERSAO CORRETA - Descomente apos implementar a solucao
        // SolutionVersion.run();
    }
}
