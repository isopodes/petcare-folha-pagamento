# Fluxograma de Funcionamento — Sistema de Folha de Pagamento (PetCare+)

Fluxo principal da execução do sistema em console, desde a inicialização da lista de colaboradores até o encerramento pelo menu interativo:

```text
[INÍCIO]
   │
   ▼
[Inicializar ArrayList<Colaborador> e SALARIO_BASE = 2000.0]
   │
   ▼
[Exibir Menu Principal (0 a 5)]
   │
   ├── Opção 1 ──► [Ler matrícula e nome (validar)] ──► [Criar ColaboradorPadrao] ──► [Adicionar na lista] ──► [Volta ao Menu]
   │
   ├── Opção 2 ──► [Ler matrícula, nome, vendas e % comissão (validar)] ──► [Criar ColaboradorComissionado] ──► [Adicionar na lista] ──► [Volta ao Menu]
   │
   ├── Opção 3 ──► [Ler matrícula, nome, peças e valor/peça (validar)] ──► [Criar ColaboradorProducao] ──► [Adicionar na lista] ──► [Volta ao Menu]
   │
   ├── Opção 4 ──► [Lista vazia?]
   │                  ├── Sim ──► [Exibir aviso de lista vazia] ──► [Volta ao Menu]
   │                  └── Não ──► [Percorrer lista e exibir dados + salário final] ──► [Volta ao Menu]
   │
   ├── Opção 5 ──► [Calcular total de colaboradores, soma da folha e média] ──► [Exibir resumo] ──► [Volta ao Menu]
   │
   ├── Opção 0 ──► [Encerrar programa] ──► [FIM]
   │
   └── Inválida ──► [Informar opção inválida] ──► [Volta ao Menu]