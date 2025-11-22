// Pessoa.java (Classe base/Superclasse - Encapsulamento)
public abstract class Pessoa {
    // Encapsulamento: atributos privados e métodos públicos (getters e setters)
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Método abstrato (demonstra um uso de Polimorfismo mais tarde)
    public abstract String identificarTipo();

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}

