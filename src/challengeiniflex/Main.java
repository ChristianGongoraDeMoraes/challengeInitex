package challengeiniflex;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


import java.util.Map;
import java.util.stream.Collectors;
import java.util.Comparator;

import java.time.Period;
public class Main {
    public static void main(String[] args) {
    	List<Funcionario> funcionarios = new ArrayList<>();

    	//3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        System.out.println("3.1 #######################");
        for (Funcionario f : funcionarios) {
            System.out.println("nome: "+f.getNome());
            System.out.println("nasc: "+f.getDataNascimento());
            System.out.println("salario: "+f.getSalario());
            System.out.println("funcao: "+f.getFuncao());
            System.out.println("-------------------------------------");
        }
        
        //3.2 – Remover o funcionário “João” da lista.
        for (int i = 0; i < funcionarios.size(); i++) {
        	if(funcionarios.get(i).getNome().equalsIgnoreCase("João")) {
        		funcionarios.remove(i);
        	}
        }
        
        System.out.println("3.2 #######################");
        for (Funcionario f : funcionarios) {
            System.out.println("nome: "+f.getNome());
            System.out.println("nasc: "+f.getDataNascimento());
            System.out.println("salario: "+f.getSalario());
            System.out.println("funcao: "+f.getFuncao());
            System.out.println("-------------------------------------");
        }
        
        //3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:
        //• informação de data deve ser exibido no formato dd/mm/aaaa;
        //• informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
        DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Locale localeBR = new Locale.Builder().setLanguage("pt").setRegion("BR").build();
        NumberFormat formatterSalario = NumberFormat.getCurrencyInstance(localeBR);
        
        System.out.println("3.3 #######################");
        for (Funcionario f : funcionarios) {
            System.out.println("nome: " + f.getNome());
            System.out.println("nasc: " + f.getDataNascimento().format(formatterData));
            System.out.println("salario: " + formatterSalario.format(f.getSalario()));
            System.out.println("funcao: " + f.getFuncao());
            System.out.println("--------------------------");
        }
        
        //3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
        for (Funcionario f : funcionarios) {
        	f.setSalario(
        			f.getSalario().add(
        					f.getSalario().multiply(new BigDecimal("0.10"))
        			)
        	);
        }
        System.out.println("3.4 #######################");
        for (Funcionario f : funcionarios) {
            System.out.println("nome: " + f.getNome());
            System.out.println("nasc: " + f.getDataNascimento().format(formatterData));
            System.out.println("salario: " + formatterSalario.format(f.getSalario()));
            System.out.println("funcao: " + f.getFuncao());
            System.out.println("--------------------------");
        }
        
        //3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
        		.collect(Collectors.groupingBy(Funcionario::getFuncao));
        
        //3.6 – Imprimir os funcionários, agrupados por função.
        System.out.println("3.6 #######################");
        for (Map.Entry<String, List<Funcionario>> entry: funcionariosPorFuncao.entrySet()) {
        	String funcao = entry.getKey();
        	
        	List<Funcionario> lista = entry.getValue();
        	
        	System.out.println("Função:" + funcao);
        	for (Funcionario f : lista) {
        	System.out.println(" - " + f.getNome());
        	}
        }
        //3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
        System.out.println("3.8 #######################");
        for (Funcionario f : funcionarios) {
        	int mesAniversario = f.getDataNascimento().getMonthValue();
        	
        	if(mesAniversario == 10 || mesAniversario == 12) {
        		System.out.println("nome: " + f.getNome());
                System.out.println("nasc: " + f.getDataNascimento().format(formatterData));
                System.out.println("salario: " + formatterSalario.format(f.getSalario()));
                System.out.println("funcao: " + f.getFuncao());
                System.out.println("--------------------------");
        	}
        }
        //3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
        int idadeMaior = -1;
        Funcionario maisVelho = new Funcionario();
        for (Funcionario f : funcionarios) {
        	int idade = Period.between(f.getDataNascimento(), LocalDate.now()).getYears();
        	if(idade > idadeMaior) {
        		idadeMaior  = idade;
        		maisVelho.setNome(f.getNome());
        		maisVelho.setFuncao(f.getFuncao());
        		maisVelho.setSalario(f.getSalario());
        		maisVelho.setDataNascimento(f.getDataNascimento());
        	}
        }
        System.out.println("3.9 #######################");
        System.out.println("nome: " + maisVelho.getNome());
        System.out.println("nasc: " + maisVelho.getDataNascimento().format(formatterData));
        System.out.println("salario: " + formatterSalario.format(maisVelho.getSalario()));
        System.out.println("funcao: " + maisVelho.getFuncao());
        System.out.println("--------------------------");
        //3.10 – Imprimir a lista de funcionários por ordem alfabética.
        List<Funcionario> funcionariosOrdenados = funcionarios.stream()
        	    .sorted(Comparator.comparing(Funcionario::getNome))
        	    .collect(Collectors.toList());

        System.out.println("3.10 #######################");

        for (Funcionario f : funcionariosOrdenados) {
        	System.out.println("Nome: " + f.getNome());
        }

        //3.11 – Imprimir o total dos salários dos funcionários.
        BigDecimal totalSalarios = BigDecimal.ZERO;
        System.out.println("3.11 #######################");
        for (Funcionario f : funcionarios) {
        	totalSalarios = totalSalarios.add(f.getSalario());
        	System.out.println("salarios: " + totalSalarios + ",nome:" + f.getNome());
        }
        System.out.println("total: " + totalSalarios);
        //3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
        System.out.println("3.12 #######################");
        for(Funcionario f : funcionarios) {
        	BigDecimal quantidadeSalariosMinimos = f.getSalario().divide(new BigDecimal("1212.00"), 2, RoundingMode.HALF_UP);
        	System.out.println("nome:" + f.getNome() + ",   quantidade salarios minimos:" + quantidadeSalariosMinimos);
        }
    }
}