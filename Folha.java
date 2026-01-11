public class Folha implements Component {
    private String nome;
    
    public Folha(String nome) {
        this.nome = nome;
    }
    
    @Override
    public void operar() {
        System.out.println("Executando operacao na folha: " + nome);
    }
    
    @Override
    public String getNome() {
        return nome;
    }
}