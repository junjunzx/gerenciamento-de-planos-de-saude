import java.util.ArrayList;
import java.util.List;

// GestorPlano.java (Agregação, Sobrecarga de Métodos, Implementação de Interface)
public class GestorPlano implements Beneficio {
    // Agregação: GestorPlano 'tem' uma lista de Beneficiarios e ProfissionalSaude
    private List<Beneficiario> beneficiarios;
    private List<ProfissionalSaude> profissionais;
    private PlanoSaude plano;

    public GestorPlano(PlanoSaude plano) {
        this.plano = plano;
        this.beneficiarios = new ArrayList<>();
        this.profissionais = new ArrayList<>();
    }

    // Sobrecarga de Métodos (Overloading): 1. Adicionar Profissional (completo)
    public void adicionarProfissional(ProfissionalSaude p) {
        this.profissionais.add(p);
        System.out.println("-> Profissional " + p.getNome() + " adicionado(a).");
    }

    // Sobrecarga de Métodos (Overloading): 2. Adicionar Profissional (simples)
    public void adicionarProfissional(String nome, String especialidade) {
        // Idade fictícia, apenas para criar o objeto
        ProfissionalSaude novoP = new ProfissionalSaude(nome, 35, especialidade);
        this.profissionais.add(novoP);
        System.out.println("-> Novo profissional " + nome + " (" + especialidade + ") criado e adicionado.");
    }

    // Sobrecarga de Métodos (Overloading): 3. Adicionar Profissional (com Plano)
    public void adicionarProfissional(ProfissionalSaude p, String planoAssociado) {
        this.profissionais.add(p);
        System.out.println("-> Profissional " + p.getNome() + " adicionado(a) e associado ao plano: " + planoAssociado);
    }
    
    // Método para adicionar Beneficiário
    public void adicionarBeneficiario(Beneficiario b) {
        this.beneficiarios.add(b);
        System.out.println("-> Beneficiário " + b.getNome() + " incluído no plano " + plano.getNomePlano() + ".");
    }

    // Implementação da Interface Beneficio
    @Override
    public void aplicarBeneficio(String descricao) {
        System.out.println("\n--- Ação do Gestor ---");
        System.out.println("O Gestor realizou a aplicação do benefício: **" + descricao + "**.");
    }
    
    // Polimorfismo: Processa uma lista de 'Pessoa' (superclasse)
    public void listarMembros() {
        System.out.println("\n--- Listagem de Membros do Plano (" + plano.getNomePlano() + ") ---");
        List<Pessoa> membros = new ArrayList<>();
        membros.addAll(beneficiarios);
        membros.addAll(profissionais);
        
        for (Pessoa p : membros) {
            // Polimorfismo em ação:
            // O mesmo método 'identificarTipo()' é chamado,
            // mas o comportamento (o resultado) é diferente
            // dependendo do tipo real do objeto (Beneficiario ou ProfissionalSaude).
            System.out.println("- Tipo: " + p.identificarTipo() + " | Nome: " + p.getNome() + " | Idade: " + p.getIdade());
        }
    }
}