import java.util.List;
import java.util.ArrayList;

public class Composite implements Component {
    private String nome;
    private List<Component> filhos = new ArrayList<>();
    
    public Composite(String nome) {
        this.nome = nome;
    }
    
    @Override
    public void operar() {
        System.out.println("Executando operacao no composite: " + nome);
        System.out.println("Filhos de " + nome + ":");
        filhos.forEach(Component::operar);
    }
    
    @Override
    public void adicionar(Component c) {
        filhos.add(c);
        System.out.println(c.getNome() + " adicionado a " + nome);
    }
    
    @Override
    public void remover(Component c) {
        filhos.remove(c);
        System.out.println(c.getNome() + " removido de " + nome);
    }
    
    @Override
    public List<Component> getFilhos() {
        return filhos;
    }
    
    @Override
    public String getNome() {
        return nome;
    }
    
    public void mostrarEstrutura(String indentacao) {
        System.out.println(indentacao + "+ " + nome);
        for (Component filho : filhos) {
            if (filho instanceof Composite) {
                ((Composite) filho).mostrarEstrutura(indentacao + "  ");
            } else {
                System.out.println(indentacao + "  - " + filho.getNome());
            }
        }
    }
}