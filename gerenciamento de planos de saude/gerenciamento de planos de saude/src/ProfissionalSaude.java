// ProfissionalSaude.java (Herança)
public class ProfissionalSaude extends Pessoa {
    private String especialidade;

    public ProfissionalSaude(String nome, int idade, String especialidade) {
        super(nome, idade);
        this.especialidade = especialidade;
    }

    @Override
    public String identificarTipo() {
        return "Profissional de Saúde";
    }

    public void realizarAtendimento(Beneficiario b) {
        System.out.println(this.getNome() + " (" + especialidade + ") atendendo " + b.getNome() + ".");
    }
}