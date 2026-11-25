public class ColaboradorProducao extends Colaborador {
    private int quantidadePecas;
    private double valorPorPeca;

    public ColaboradorProducao(int matricula, String nome, int quantidadePecas, double valorPorPeca) {
        super(matricula, nome);
        setQuantidadePecas(quantidadePecas);
        setValorPorPeca(valorPorPeca);
    }

    public int getQuantidadePecas() {
        return quantidadePecas;
    }

    public void setQuantidadePecas(int quantidadePecas) {
        if (quantidadePecas < 0) {
            throw new IllegalArgumentException("A quantidade de peças não pode ser negativa.");
        }
        this.quantidadePecas = quantidadePecas;
    }

    public double getValorPorPeca() {
        return valorPorPeca;
    }

    public void setValorPorPeca(double valorPorPeca) {
        if (valorPorPeca < 0) {
            throw new IllegalArgumentException("O valor por peça não pode ser negativo.");
        }
        this.valorPorPeca = valorPorPeca;
    }

    public double calcularProdutividade() {
        return quantidadePecas * valorPorPeca;
    }

    @Override
    public String getTipoColaborador() {
        return "Produção";
    }

    @Override
    public double getValorBeneficio() {
        return calcularProdutividade();
    }

    @Override
    public String getDescricaoBeneficio() {
        return "Produtividade";
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularProdutividade();
    }
}