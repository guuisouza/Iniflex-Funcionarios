# Teste Prático de Programação - Indústria de Funcionários

Este projeto Java foi desenvolvido como parte de um teste prático para gerenciamento de funcionários de uma indústria, com diversos requisitos funcionais.

## Estrutura do Projeto

### Classes Principais

1. **Pessoa**
   - Atributos:
     - `nome` (String)
     - `dataNascimento` (LocalDate)

2. **Funcionario** (estende Pessoa)
   - Atributos adicionais:
     - `salario` (BigDecimal)
     - `funcao` (String)
   - Métodos relevantes:
     - `aumentarSalario()` - Aplica aumento de 10%
     - `fazAniversarioEmOutDez()` - Verifica aniversário nos meses 10 ou 12
     - `calcularIdade()` - Calcula idade com base na data de nascimento

3. **Main** - Classe principal com a lógica de execução

## Funcionalidades Implementadas

### Requisitos Cumpridos

1. **Inserção de Funcionários**
   - Todos os funcionários foram inseridos conforme tabela fornecida

2. **Remoção de Funcionário**
   - João foi removido da lista

3. **Impressão de Funcionários Formatada**
   - Dados exibidos com:
     - Datas no formato dd/mm/aaaa
     - Valores numéricos com separadores corretos

4. **Aumento Salarial**
   - Todos os funcionários receberam aumento de 10%

5. **Aniversariantes**
   - Funcionários que fazem aniversário em outubro (10) e dezembro (12) são listados

6. **Funcionário Mais Velho**
   - Identificado e exibido com nome e idade

7. **Ordenação Alfabética**
   - Funcionários listados em ordem alfabética

8. **Total de Salários**
   - Soma total dos salários calculada e exibida

9. **Salários em Mínimos**
   - Cada funcionário tem seu salário convertido para salários mínimos (R$1212,00)

### Requisitos Parcialmente Implementados/Pendentes

1. **Agrupamento por Função (3.5 e 3.6)**
   - Lógica iniciada mas não completada por falta de familiaridade com a sintaxe específica de Maps em Java
   - Comentário no código indica a intenção da implementação

## Como Executar

1. Clone o repositório
2. Importe o projeto em sua IDE Java preferida (Eclipse, NetBeans, IntelliJ)
3. Execute a classe `Main` no pacote `guilherme.challenge.application`

## Observações

- O projeto demonstra conhecimento em:
  - Orientação a Objetos
  - Manipulação de datas com LocalDate
  - Operações matemáticas com BigDecimal
  - Streams e Lambda expressions
  - Formatação de saída
  - Coleções Java (List, Map)

- O código contém comentários explicativos onde houve dificuldades ou decisões específicas foram tomadas

## Autor

Guilherme Dilio de Souza - Desenvolvido como parte de processo seletivo
