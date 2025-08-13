package guilherme.challenge.application;

import guilherme.challenge.entities.Funcionario;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.*;

import static guilherme.challenge.entities.Funcionario.calcularIdade;

public class Main {
  public static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");

  public static void main(String[] args) {
    // 3.1 Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
    List<Funcionario> funcionarios = new ArrayList<>(List.of(
            new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"),
            new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"),
            new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"),
            new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"),
            new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"),
            new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"),
            new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"),
            new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"),
            new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"),
            new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente")
    ));

    // 3.2 Remover o funcionário “João” da lista.
    funcionarios.removeIf(funcionario -> Objects.equals(funcionario.getNome(), "João"));

    // 3.3  Imprimir todos os funcionários com todas suas informações, sendo que (formatacao de data/valor num)
    System.out.printf("Listando todos os funcionários: " + funcionarios.toString());
    System.out.println();

    // 3.4 Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
    funcionarios.forEach(funcionario -> funcionario.aumentarSalario(funcionario.getSalario()));

    System.out.println();
    System.out.printf("Lista atualizada de todos os funcionários com aumento de 10 por cento no salário: " + funcionarios.toString());
    System.out.println();

    // 3.5 e 3.6 Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
    Map<String, List<Funcionario>> funcionariosPorFuncao = new HashMap<>();

    funcionarios.forEach(funcionario -> {
      // Tentei desenrolar sozinho algo aqui mas me falta conhecimento da sintaxe dessa linguagem
      // Me recordo apenas de como declarar um Map mas não lembro como utilizar ele a fundo
      // O que pensei foi em verificar para cada funcionario se a funcao dele ja foi declarada antes no map, e se não
      // criar uma lista V para essa funcao K e ir adicionando os funcionarios que baterem com tal funcao K na lista
    });

    // 3.8  Imprimir os funcionários que fazem aniversário no mês 10 e 12.
    List<Funcionario> aniversariantesOutDez = new ArrayList<>();

    funcionarios.forEach(funcionario -> {
      boolean aniversariante = funcionario.fazAniversarioEmOutDez(funcionario.getDataNascimento());

      if(aniversariante) {
        aniversariantesOutDez.add(funcionario);
      }
    });

    System.out.println();
    System.out.printf("Listando os funcionários aniversariantes de Outubro/Dezembro: " + aniversariantesOutDez.toString());

    // 3.9 Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
    System.out.println();
    Funcionario maisVelho = funcionarios.stream().min(Comparator.comparing(Funcionario::getDataNascimento)).orElse(null);

    if (maisVelho != null) {
      int idade = calcularIdade(maisVelho.getDataNascimento(), LocalDate.now());
      System.out.printf("O funcionário mais velho é: " + maisVelho.getNome() + " | " + "Idade: " + idade);
      System.out.println();
    }

    // 3.10 Imprimir a lista de funcionários por ordem alfabética.
    List<Funcionario> funcionariosOrdenados = funcionarios.stream().sorted(Comparator.comparing(Funcionario::getNome)).toList();
    System.out.println();
    System.out.printf("Listando funcionários em ordem alfabetica: " + funcionariosOrdenados.toString());

    // 3.11 – Imprimir o total dos salários dos funcionários.
    BigDecimal totalSalarioFuncionarios = BigDecimal.ZERO;
    for (Funcionario funcionario : funcionarios) {
      totalSalarioFuncionarios = totalSalarioFuncionarios.add(funcionario.getSalario());
    }

    NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
    numberFormatter.setMinimumFractionDigits(2);
    numberFormatter.setMaximumFractionDigits(2);

    System.out.println();
    System.out.printf("O total de salário dos funcionários é: R$ %s%n",
            numberFormatter.format(totalSalarioFuncionarios));
    System.out.println();

    // 3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
    System.out.println("Lista de quantos salários minimos cada funcionário recebe: ");
    for (Funcionario f : funcionarios) {
      BigDecimal totalSalarios = f.getSalario().divide(SALARIO_MINIMO, 2, RoundingMode.HALF_DOWN);
      System.out.println(f.getNome() + " - " + totalSalarios + " salários mínimos");
    }
  }
}