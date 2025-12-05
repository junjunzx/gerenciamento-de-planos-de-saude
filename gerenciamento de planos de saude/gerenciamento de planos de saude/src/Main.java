public class Main {
    public static void main(String[] args) {

        PlanoSaude plano1 = new PlanoSaude("Plano Premium Familiar", 500.00);
        GestorPlano gestor = new GestorPlano(plano1);

        Beneficiario b1 = new Beneficiario("Alice Silva", 30, "A9876");
        ProfissionalSaude p1 = new ProfissionalSaude("Dr. Carlos Mendes", 45, "Cardiologia");

        gestor.adicionarBeneficiario(b1);
        gestor.adicionarProfissional(p1);

        gestor.adicionarProfissional("Dra. Beatriz Santos", "Dermatologia"); 
        gestor.adicionarProfissional(new ProfissionalSaude("Enf. Eduardo Lima", 28, "Enfermagem"), "Premium"); 
        
        gestor.listarMembros(); 
        
        System.out.println("\n--- Informações ---");
        System.out.println("Beneficiário: " + b1.getNome() + " | Carteirinha: " + b1.getNumeroCarteirinha());
        p1.realizarAtendimento(b1);
        
        gestor.aplicarBeneficio("Autorização para Ressonância Magnética"); 
    }
}