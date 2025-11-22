// Beneficiario.java (Herança)
public class Beneficiario extends Pessoa {
    private String numeroCarteirinha;

    public Beneficiario(String nome, int idade, String numeroCarteirinha) {
        super(nome, idade); // Chama o construtor da superclasse Pessoa
        this.numeroCarteirinha = numeroCarteirinha;
    }

    @Override
    public String identificarTipo() {
        return "Beneficiário";
    }

    public String getNumeroCarteirinha() {
        return numeroCarteirinha;
    }
}