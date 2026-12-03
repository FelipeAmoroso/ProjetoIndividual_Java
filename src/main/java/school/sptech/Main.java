package school.sptech;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Integer opcao = -1;

        while (opcao != 0) {
            System.out.println("\n GESTÃO DE FUNCIONÁRIOS");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Cadastrar gerente");
            System.out.println("3 - Listar todos");
            System.out.println("4 - Buscar por nome");
            System.out.println("0 - Sair");
            opcao = lerInteiro("Escolha: ");

            try {
                if (opcao == 1) {
                    Funcionario f = new Funcionario(
                            lerTexto("Nome: "),
                            lerTexto("CPF: "),
                            lerInteiro("Salário: "));
                    f.inserir();
                    System.out.println("Funcionário cadastrado com id " + f.getId());

                } else if (opcao == 2) {
                    Gerente g = new Gerente(
                            lerTexto("Nome: "),
                            lerTexto("CPF: "),
                            lerInteiro("Salário: "),
                            lerTexto("Departamento: "),
                            lerInteiro("Bônus: "));
                    g.inserir();
                    System.out.println("Gerente cadastrado com id " + g.getId());

                } else if (opcao == 3) {
                    imprimir(Funcionario.listar());

                } else if (opcao == 4) {
                    imprimir(Funcionario.buscarPorNome(lerTexto("Nome (ou parte): ")));

                } else if (opcao != 0) {
                    System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        System.out.println("Até mais!");
    }

    static void imprimir(List<Funcionario> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        }
        for (Funcionario f : lista) {
            System.out.println(f);
        }
    }

    static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine().trim();
    }

    static Integer lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }
}
