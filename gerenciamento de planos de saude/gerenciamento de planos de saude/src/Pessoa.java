public abstract class Pessoa {

    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public abstract String identificarTipo();

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}

