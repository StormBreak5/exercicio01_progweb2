package org.example;

public class Main {
    public static void main(String[] args) {
        Avo avo = new Avo("João", 75);
        Pai pai = new Pai("Carlos", "Engenheiro");
        Filho filho = new Filho("Pedro", 8);

        ReflexaoAnalyzer analyzer = new ReflexaoAnalyzer();
        
        System.out.println("ANALISE COMPLETA DO AVO:");
        System.out.println("========================");
        analyzer.analisarCompleto(avo);
        
        System.out.println("\n\nANALISE COMPLETA DO PAI:");
        System.out.println("========================");
        analyzer.analisarCompleto(pai);
        
        System.out.println("\n\nANALISE COMPLETA DO FILHO:");
        System.out.println("==========================");
        analyzer.analisarCompleto(filho);

        System.out.println("\n\n=== EXEMPLO: APENAS ATRIBUTOS DO FILHO ===");
        analyzer.listarAtributos(filho);
        
        System.out.println("\n=== EXEMPLO: APENAS MÉTODOS DO FILHO ===");
        analyzer.listarMetodos(filho);
    }
}
