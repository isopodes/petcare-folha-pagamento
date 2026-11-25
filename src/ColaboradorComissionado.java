public class ColaboradorComissionado extends Colaborador {
    private double valorVendas;
    private double percentualComissao;

    public ColaboradorComissionado(int matricula, String nome, double valorVendas, double percentualComissao) {
        super(matricula, nome);
        setValorVendas(valorVendas);
        setPercentualComissao(percentualComissao);
    }

    public double getValorVendas() {
        return valorVendas;
    }

    public void setValorVendas(double valorVendas) {
        if (valorVendas < 0) {
            throw new IllegalArgumentException("O valor de vendas não pode ser negativo.");
        }
        this.valorVendas = valorVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        if (percentualComissao < 0) {
            throw new IllegalArgumentException("O percentual de comissão não pode ser negativo.");
        }
        this.percentualComissao = percentualComissao;
    }

    public double calcularComissao() {
        return (valorVendas * percentualComissao) / 100.0;
    }

    @Override
    public String getTipoColaborador() {
        return "Comissionado";
    }

    @Override
    public double getValorBeneficio() {
        return calcularComissao();
    }

    @Override
    public String getDescricaoBeneficio() {
        return "Comissão";
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularComissao();
    }
}