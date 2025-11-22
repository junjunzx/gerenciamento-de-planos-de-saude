// Main.java (Demonstração)
public class Main {
    public static void main(String[] args) {
        
        // 1. Criação do Plano
        PlanoSaude plano1 = new PlanoSaude("Plano Premium Familiar", 500.00);
        GestorPlano gestor = new GestorPlano(plano1);

        // 2. Criação dos Membros
        Beneficiario b1 = new Beneficiario("Alice Silva", 30, "A9876");
        ProfissionalSaude p1 = new ProfissionalSaude("Dr. Carlos Mendes", 45, "Cardiologia");

        // 3. Agregação: Adicionando membros ao gestor
        gestor.adicionarBeneficiario(b1);
        gestor.adicionarProfissional(p1);

        // Sobrecarga de Métodos (Overloading) em ação:
        // O método 'adicionarProfissional' é chamado com diferentes argumentos
        gestor.adicionarProfissional("Dra. Beatriz Santos", "Dermatologia"); // Uso da Sobrecarga 2
        gestor.adicionarProfissional(new ProfissionalSaude("Enf. Eduardo Lima", 28, "Enfermagem"), "Premium"); // Uso da Sobrecarga 3
        
        // 4. Polimorfismo: Listando e identificando tipos
        gestor.listarMembros(); // Demonstra o Polimorfismo com identificarTipo()
        
        // 5. Encapsulamento e Ações
        System.out.println("\n--- Informações ---");
        System.out.println("Beneficiário: " + b1.getNome() + " | Carteirinha: " + b1.getNumeroCarteirinha());
        p1.realizarAtendimento(b1);
        
        // 6. Interfaces: Usando o método da interface
        gestor.aplicarBeneficio("Autorização para Ressonância Magnética"); // Demonstra a Interface Beneficio
    }
}