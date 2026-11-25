
# CAPA

**Curso:** Análise e Desenvolvimento de Sistemas  
**Unidade Curricular:** Algoritmos e Programação  
**Atividade:** Projeto A3 — Sistema de Folha de Pagamento em Java  
**Tema:** PetCare+

**Integrantes do Grupo:**
- Júlia Heloiza Campos Henriques
- Maria Eduarda Santiago dos Reis
- Wesley Henrique da Silva
- Thiago Vilaça Caldeira
---

# 1. OBJETIVO

Desenvolver um sistema em Java para cadastro de colaboradores e cálculo de folha de pagamento, aplicando os conceitos fundamentais da linguagem e da Programação Orientada a Objetos (POO), como classes, objetos, herança, encapsulamento, estruturas de decisão, laços de repetição, validação de dados e manipulação de listas com `ArrayList`.

---

# 2. DESCRIÇÃO DO PROJETO

O projeto simula o módulo de folha de pagamento da **PetCare+**, permitindo registrar colaboradores de três categorias a partir de um salário base fixo de R$ 2.000,00, definido pela constante `SALARIO_BASE` na superclasse `Colaborador`.

A estrutura do sistema foi dividida em cinco classes:

- **`Colaborador`:** classe base com os atributos privados `matricula`, `nome` e `salarioBase`, além dos métodos *getters* e *setters*, `calcularSalarioFinal()` e `exibirDados()`.
- **`ColaboradorPadrao`:** subclasse que herda de `Colaborador` sem atributos adicionais, mantendo o salário final igual ao salário base.
- **`ColaboradorComissionado`:** subclasse que adiciona `valorVendas` e `percentualComissao`, calculando a comissão por `(valorVendas * percentualComissao) / 100` e somando ao salário base.
- **`ColaboradorProducao`:** subclasse que adiciona `quantidadePecas` e `valorPorPeca`, calculando a produtividade por `quantidadePecas * valorPorPeca` e somando ao salário base.
- **`Principal`:** classe responsável pela interface em console, gerenciando o `ArrayList<Colaborador>`, o menu interativo de opções (`0` a `5`), a validação de entradas (bloqueando valores negativos, textos vazios, entradas não numéricas e matrículas repetidas) e os métodos auxiliares do resumo da folha (quantidade total de colaboradores, soma total dos salários e média salarial).

---

# 3. CÓDIGO FONTE

## 3.1. `Colaborador.java`

```java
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