package guilherme.challenge.entities;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Funcionario extends Pessoa {

  private BigDecimal salario;
  private String funcao;

  public Funcionario(){}

  public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
    super(nome, dataNascimento);
    this.salario = salario;
    this.funcao = funcao;
  }

  public BigDecimal getSalario() {
    return salario;
  }

  public void setSalario(BigDecimal salario) {
    this.salario = salario;
  }

  public String getFuncao() {
    return funcao;
  }

  public void setFuncao(String funcao) {
    this.funcao = funcao;
  }

  public void aumentarSalario(BigDecimal salario) {
    BigDecimal aumento = new BigDecimal("0.10");
    BigDecimal novoSalario = salario.add(salario.multiply(aumento)).setScale(2, RoundingMode.HALF_UP);
    this.setSalario(novoSalario);
  }

  public boolean fazAniversarioEmOutDez(LocalDate dataNascimento) {
    int numeroDoMes = dataNascimento.getMonthValue();

    return numeroDoMes == 10 || numeroDoMes == 12;
  }

  public static int calcularIdade(LocalDate nascimento, LocalDate hoje) {
    return Period.between(nascimento, hoje).getYears();
  }

  @Override
  public String toString() {
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("pt", "BR"));

    return String.format(
            "{ Nome: %s, Data de Nascimento: %s, Salário: %s, Função: %s }",
            super.getNome(),
            super.getDataNascimento().format(dateFormatter),
            numberFormatter.format(getSalario()),
            funcao
    );
  }

}
