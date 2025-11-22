// PlanoSaude.java (Classe simples)
public class PlanoSaude {
    private String nomePlano;
    private double valorMensalidade;

    public PlanoSaude(String nomePlano, double valorMensalidade) {
        this.nomePlano = nomePlano;
        this.valorMensalidade = valorMensalidade;
    }

    public String getNomePlano() {
        return nomePlano;
    }
}