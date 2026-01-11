public class Main {
public static void main(String[] args) {
        System.out.println("COMPOSITE:\n");
        
        // Criar componentes
        Component arquivo1 = new Folha("arquivo1.txt");
        Component arquivo2 = new Folha("arquivo2.jpg");
        Component arquivo3 = new Folha("arquivo3.pdf");
        Component arquivo4 = new Folha("arquivo4.docx");
        
        Composite pasta1 = new Composite("Documentos");
        Composite pasta2 = new Composite("Imagens");
        Composite pasta3 = new Composite("Trabalho");
        
        // Montar estrutura hierárquica
        System.out.println("Montando estrutura");
        pasta1.adicionar(arquivo1);
        pasta1.adicionar(arquivo3);
        
        pasta2.adicionar(arquivo2);
        
        pasta3.adicionar(arquivo4);
        pasta3.adicionar(pasta1); // Composite dentro de composite
        
        Composite raiz = new Composite("C:");
        raiz.adicionar(pasta2);
        raiz.adicionar(pasta3);
        
        // Mostrar estrutura
        System.out.println("\nEstrutura hierarquica:");
        raiz.mostrarEstrutura("");
        
        System.out.println("\nDemostrando operacoes");
        System.out.println("\nExecutando operacao na raiz");
        raiz.operar();
        
        System.out.println("\nExecutando operacao em pasta1");
        pasta1.operar();
        
        System.out.println("\nExecutando operacao em arquivo individual");
        arquivo1.operar();
        
        System.out.println("\nDemostrando remocao");
        System.out.println("\nRemovendo pasta2 da raiz");
        raiz.remover(pasta2);
        
        System.out.println("\nNova estrutura");
        raiz.mostrarEstrutura("");
    }
}