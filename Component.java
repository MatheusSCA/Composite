import java.util.List;
import java.util.ArrayList;

public interface Component {
    void operar();
    //implementação de folhas vazia para padrão
    default void adicionar(Component c) {   
    }
    
    default void remover(Component c) {
    }
    
    default List<Component> getFilhos() {
        return new ArrayList<>();
    }
    
    String getNome();
}