import java.util.ArrayList;
import java.util.List;

public class GestorPlano implements Beneficio {

    private List<Beneficiario> beneficiarios;
    private List<ProfissionalSaude> profissionais;
    private PlanoSaude plano;

    public GestorPlano(PlanoSaude plano) {
        this.plano = plano;
        this.beneficiarios = new ArrayList<>();
        this.profissionais = new ArrayList<>();
    }

    public void adicionarProfissional(ProfissionalSaude p) {
        this.profissionais.add(p);
        System.out.println("-> Profissional " + p.getNome() + " adicionado(a).");
    }

    public void adicionarProfissional(String nome, String especialidade) {
        ProfissionalSaude novoP = new ProfissionalSaude(nome, 35, especialidade);
        this.profissionais.add(novoP);
        System.out.println("-> Novo profissional " + nome + " (" + especialidade + ") criado e adicionado.");
    }

    public void adicionarProfissional(ProfissionalSaude p, String planoAssociado) {
        this.profissionais.add(p);
        System.out.println("-> Profissional " + p.getNome() + " adicionado(a) e associado ao plano: " + planoAssociado);
    }
    
    public void adicionarBeneficiario(Beneficiario b) {
        this.beneficiarios.add(b);
        System.out.println("-> Beneficiário " + b.getNome() + " incluído no plano " + plano.getNomePlano() + ".");
    }

    @Override
    public void aplicarBeneficio(String descricao) {
        System.out.println("\n--- Ação do Gestor ---");
        System.out.println("O Gestor realizou a aplicação do benefício: **" + descricao + "**.");
    }
    
    public void listarMembros() {
        System.out.println("\n--- Listagem de Membros do Plano (" + plano.getNomePlano() + ") ---");
        List<Pessoa> membros = new ArrayList<>();
        membros.addAll(beneficiarios);
        membros.addAll(profissionais);
        
        for (Pessoa p : membros) {
            System.out.println("- Tipo: " + p.identificarTipo() + " | Nome: " + p.getNome() + " | Idade: " + p.getIdade());
        }
    }
}