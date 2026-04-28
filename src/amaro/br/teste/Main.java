package amaro.br.teste;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Pessoa> pessoas = new ArrayList<>();
        PessoaService service = new PessoaService();

        System.out.println("Digite nome e sexo (ex: Maria,F). Digite 'sair' para finalizar:");

        while (true) {
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("sair")) {
                break;
            }

            String[] dados = entrada.split(",");

            if (dados.length == 2) {
                pessoas.add(new Pessoa(dados[0].trim(), dados[1].trim()));
            } else {
                System.out.println("Formato inválido!");
            }
        }

        System.out.println("\nLista completa:");
        pessoas.forEach(System.out::println);

        List<Pessoa> mulheres = service.filtrarMulheres(pessoas);

        System.out.println("\nLista de mulheres:");
        mulheres.forEach(System.out::println);

        scanner.close();
    }
}