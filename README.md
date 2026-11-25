# PetCare+ — Sistema de Folha de Pagamento (Projeto A3 - Java)

Projeto prático desenvolvido para a disciplina de **Algoritmos e Programação**, aplicando Programação Orientada a Objetos (POO), coleções (`ArrayList`), estruturas de controle e validação de entradas em Java, contextualizado para a operação da **PetCare+**.

## Integrantes
- Júlia Heloiza Campos Henriques
- Maria Eduarda Santiago dos Reis
- Wesley Henrique da Silva
- Thiago Vilaça Caldeira

## Estrutura do Projeto
- `src/Colaborz
- ador.java`: superclasse com constante `SALARIO_BASE = 2000.0`, atributos privados, *getters/setters* e métodos de cálculo e exibição.
- `src/ColaboradorPadrao.java`: subclasse para colaboradores com remuneração igual ao salário base.
- `src/ColaboradorComissionado.java`: subclasse com cálculo de comissão sobre vendas somado ao salário base.
- `src/ColaboradorProducao.java`: subclasse com cálculo de produtividade por peça somado ao salário base.
- `src/Principal.java`: menu interativo (`0` a `5`), `ArrayList<Colaborador>`, validações e resumo da folha de pagamento.
- `docs/`: fluxograma do sistema e documentação escrita da A3.

## Como Executar no IntelliJ IDEA
1. Abra a pasta `petcare-folha-pagamento` no IntelliJ IDEA.
2. Garanta que a pasta `src` esteja marcada como *Sources Root* e que um JDK (ex.: JDK 21) esteja configurado em *Project Structure*.
3. Execute a classe `Principal.java`.