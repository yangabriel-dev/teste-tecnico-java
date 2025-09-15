import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Principal {
    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        // 3.1 – Inserir todos os funcionários
        System.out.println("3.1 - Inserindo funcionários...");
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 4), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Davi", LocalDate.of(1996, 11, 14), new BigDecimal("2427.24"), "Eletricista"));
        funcionarios.add(new Funcionario("Valentina", LocalDate.of(1995, 2, 22), new BigDecimal("5500.00"), "Coordenador"));
        System.out.println("----------------------------------------------------------------");


        // 3.2 – Remover o funcionário “João” da lista
        System.out.println("3.2 - Removendo funcionário 'João'...");
        funcionarios.removeIf(f -> f.getNome().equals("João"));
        System.out.println("----------------------------------------------------------------");


        // 3.3 – Imprimir todos os funcionários com todas suas informações
        System.out.println("3.3 - Exibindo todos os funcionários:");
        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }
        System.out.println("----------------------------------------------------------------");

        
        // 3.4 – Aumentar o salário dos funcionários em 10%
        System.out.println("3.4 - Aplicando aumento de 10% no salário...");
        for (Funcionario f : funcionarios) {
            BigDecimal aumento = f.getSalario().multiply(new BigDecimal("0.10"));
            f.setSalario(f.getSalario().add(aumento));
        }
        System.out.println("Aumento aplicado! (verificar na próxima impressão)");
        System.out.println("----------------------------------------------------------------");


        // 3.5 – Agrupar os funcionários por função
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));


        // 3.6 – Imprimir os funcionários, agrupados por função
        System.out.println("3.6 - Funcionários agrupados por função:");
        funcionariosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("\nFunção: " + funcao);
            lista.forEach(System.out::println);
        });
        System.out.println("----------------------------------------------------------------");


        // 3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12
        System.out.println("3.8 - Aniversariantes de Outubro (mês 10) e Dezembro (mês 12):");
        funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12)
                .forEach(System.out::println);
        System.out.println("----------------------------------------------------------------");


        // 3.9 – Imprimir o funcionário com a maior idade
        System.out.println("3.9 - Funcionário com a maior idade:");
        Funcionario maisVelho = Collections.min(funcionarios, Comparator.comparing(Funcionario::getDataNascimento));
        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.println("Nome: " + maisVelho.getNome() + ", Idade: " + idade);
        System.out.println("----------------------------------------------------------------");


        // 3.10 – Imprimir a lista de funcionários por ordem alfabética
        System.out.println("3.10 - Lista de funcionários por ordem alfabética:");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(System.out::println);
        System.out.println("----------------------------------------------------------------");


        // 3.11 – Imprimir o total dos salários dos funcionários
        System.out.println("3.11 - Total dos salários:");
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Locale brasil = Locale.forLanguageTag("pt-BR");
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(brasil);
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat moneyFormatter = new DecimalFormat("#,##0.00", symbols);

        System.out.println("Total: " + moneyFormatter.format(totalSalarios));
        System.out.println("----------------------------------------------------------------");


        // 3.12 – Imprimir quantos salários mínimos ganha cada funcionário
        System.out.println("3.12 - Salários em relação ao salário mínimo (R$1212.00):");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        for (Funcionario f : funcionarios) {
            BigDecimal salariosMinimos = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + salariosMinimos + " salários mínimos.");
        }
        System.out.println("----------------------------------------------------------------");
    }
}
