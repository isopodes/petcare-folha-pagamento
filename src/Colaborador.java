public class Colaborador {
    public static final double SALARIO_BASE = 2000.0;

    private int matricula;
    private String nome;
    private double salarioBase;

    public Colaborador(int matricula, String nome) {
        setMatricula(matricula);
        setNome(nome);
        setSalarioBase(SALARIO_BASE);
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        if (matricula <= 0) {
            throw new IllegalArgumentException("A matrícula deve ser um número positivo.");
        }
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode estar vazio.");
        }
        this.nome = nome.trim();
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase < 0) {
            throw new IllegalArgumentException("O salário base não pode ser negativo.");
        }
        this.salarioBase = salarioBase;
    }

    public String getTipoColaborador() {
        return "Colaborador";
    }

    public double getValorBeneficio() {
        return 0.0;
    }

    public String getDescricaoBeneficio() {
        return "Benefício adicional";
    }

    public double calcularSalarioFinal() {
        return salarioBase;
    }

    public void exibirDados() {
        System.out.println("----------------------------------------");
        System.out.println("Empresa: PetCare+");
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + getTipoColaborador());
        System.out.printf("Salário Base: R$ %.2f%n", salarioBase);
        if (getValorBeneficio() > 0) {
            System.out.printf("%s: R$ %.2f%n", getDescricaoBeneficio(), getValorBeneficio());
        }
        System.out.printf("Salário Final: R$ %.2f%n", calcularSalarioFinal());
        System.out.println("----------------------------------------");
    }
}