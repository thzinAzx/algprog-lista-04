import java.util.Scanner;

public class Exercicios2 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║           MENU DE EXERCÍCIOS             ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  1.  Validar nota (0 a 10)               ║");
            System.out.println("║  2.  Login: senha diferente do nome       ║");
            System.out.println("║  3.  Cadastro com validações              ║");
            System.out.println("║  4.  Anos para país A superar país B      ║");
            System.out.println("║  5.  Ex. 4 com entradas do usuário        ║");
            System.out.println("║  6.  Imprimir 1 a 20                      ║");
            System.out.println("║  7.  Maior de 5 números                   ║");
            System.out.println("║  8.  Soma e média de 5 números            ║");
            System.out.println("║  9.  Ímpares entre 1 e 50                 ║");
            System.out.println("║  10. Intervalo entre dois inteiros        ║");
            System.out.println("║  0.  Sair                                 ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:  exercicio1();  break;
                case 2:  exercicio2();  break;
                case 3:  exercicio3();  break;
                case 4:  exercicio4();  break;
                case 5:  exercicio5();  break;
                case 6:  exercicio6();  break;
                case 7:  exercicio7();  break;
                case 8:  exercicio8();  break;
                case 9:  exercicio9();  break;
                case 10: exercicio10(); break;
                case 0:  System.out.println("\nEncerrando. Até mais!"); break;
                default: System.out.println("\nOpção inválida!");
            }
        }
    }

    static void exercicio1() {
        System.out.println("\n── Exercício 1: Validar nota ──");
        double nota = -1;
        while (nota < 0 || nota > 10) {
            System.out.print("Digite uma nota entre 0 e 10: ");
            nota = sc.nextDouble();
            if (nota < 0 || nota > 10) {
                System.out.println("Valor inválido! A nota deve estar entre 0 e 10.");
            }
        }
        System.out.println("Nota válida: " + nota);
    }

    static void exercicio2() {
        System.out.println("\n── Exercício 2: Login ──");
        sc.nextLine();
        String nome = "";
        String senha = "";
        boolean valido = false;
        while (!valido) {
            System.out.print("Nome de usuário: ");
            nome = sc.nextLine();
            System.out.print("Senha: ");
            senha = sc.nextLine();
            if (senha.equals(nome)) {
                System.out.println("Erro: a senha não pode ser igual ao nome do usuário!");
            } else {
                valido = true;
            }
        }
        System.out.println("Cadastro aceito para o usuário: " + nome);
    }

    static void exercicio3() {
        System.out.println("\n── Exercício 3: Cadastro com validações ──");
        sc.nextLine();

        String nome = "";
        while (nome.length() <= 3) {
            System.out.print("Nome (mais de 3 caracteres): ");
            nome = sc.nextLine();
            if (nome.length() <= 3) {
                System.out.println("Nome inválido! Deve ter mais de 3 caracteres.");
            }
        }

        int idade = -1;
        while (idade < 0 || idade > 150) {
            System.out.print("Idade (0 a 150): ");
            idade = sc.nextInt();
            if (idade < 0 || idade > 150) {
                System.out.println("Idade inválida!");
            }
        }

        double salario = 0;
        while (salario <= 0) {
            System.out.print("Salário (maior que zero): ");
            salario = sc.nextDouble();
            if (salario <= 0) {
                System.out.println("Salário inválido!");
            }
        }
        sc.nextLine();

        String sexo = "";
        while (!sexo.equals("f") && !sexo.equals("m")) {
            System.out.print("Sexo (f/m): ");
            sexo = sc.nextLine().toLowerCase();
            if (!sexo.equals("f") && !sexo.equals("m")) {
                System.out.println("Sexo inválido! Digite 'f' ou 'm'.");
            }
        }

        String ec = "";
        while (!ec.equals("s") && !ec.equals("c") && !ec.equals("v") && !ec.equals("d")) {
            System.out.print("Estado civil (s=solteiro, c=casado, v=viúvo, d=divorciado): ");
            ec = sc.nextLine().toLowerCase();
            if (!ec.equals("s") && !ec.equals("c") && !ec.equals("v") && !ec.equals("d")) {
                System.out.println("Estado civil inválido!");
            }
        }

        System.out.println("\nCadastro realizado com sucesso!");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.printf("Salário: R$ %.2f%n", salario);
        System.out.println("Sexo: " + sexo);
        System.out.println("Estado civil: " + ec);
    }

    static void exercicio4() {
        System.out.println("\n── Exercício 4: Anos para A superar B ──");
        double popA = 80000;
        double popB = 200000;
        double taxaA = 0.03;
        double taxaB = 0.015;
        int anos = 0;

        while (popA < popB) {
            popA *= (1 + taxaA);
            popB *= (1 + taxaB);
            anos++;
        }

        System.out.printf("Anos necessários: %d%n", anos);
        System.out.printf("População A: %.0f | População B: %.0f%n", popA, popB);
    }

    static void exercicio5() {
        System.out.println("\n── Exercício 5: Anos para A superar B (entrada do usuário) ──");
        sc.nextLine();
        char repetir = 's';

        while (repetir == 's') {
            double popA = 0, popB = 0, taxaA = -1, taxaB = -1;

            while (popA <= 0) {
                System.out.print("População inicial do país A: ");
                popA = sc.nextDouble();
                if (popA <= 0) System.out.println("Valor inválido!");
            }
            while (taxaA < 0) {
                System.out.print("Taxa de crescimento de A (ex: 3 para 3%): ");
                taxaA = sc.nextDouble() / 100;
                if (taxaA < 0) System.out.println("Taxa inválida!");
            }
            while (popB <= 0) {
                System.out.print("População inicial do país B: ");
                popB = sc.nextDouble();
                if (popB <= 0) System.out.println("Valor inválido!");
            }
            while (taxaB < 0) {
                System.out.print("Taxa de crescimento de B (ex: 1.5 para 1.5%): ");
                taxaB = sc.nextDouble() / 100;
                if (taxaB < 0) System.out.println("Taxa inválida!");
            }

            if (popA >= popB && taxaA <= taxaB) {
                System.out.println("A já é maior ou igual a B e não cresce mais rápido. Impossível A superar B.");
            } else if (popA >= popB) {
                System.out.println("A já é maior ou igual a B desde o início (0 anos necessários).");
            } else {
                int anos = 0;
                while (popA < popB) {
                    popA *= (1 + taxaA);
                    popB *= (1 + taxaB);
                    anos++;
                }
                System.out.printf("Anos necessários: %d%n", anos);
                System.out.printf("População A: %.0f | População B: %.0f%n", popA, popB);
            }

            sc.nextLine();
            System.out.print("\nDeseja repetir? (s/n): ");
            repetir = sc.nextLine().toLowerCase().charAt(0);
        }
    }

    static void exercicio6() {
        System.out.println("\n── Exercício 6: Números de 1 a 20 ──");
        System.out.println("Um abaixo do outro:");
        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }
        System.out.println("\nUm ao lado do outro:");
        for (int i = 1; i <= 20; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static void exercicio7() {
        System.out.println("\n── Exercício 7: Maior de 5 números ──");
        double maior = Double.MIN_VALUE;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número: ");
            double n = sc.nextDouble();
            if (n > maior) {
                maior = n;
            }
        }
        System.out.println("Maior número: " + maior);
    }

    static void exercicio8() {
        System.out.println("\n── Exercício 8: Soma e média de 5 números ──");
        double soma = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número: ");
            soma += sc.nextDouble();
        }
        System.out.printf("Soma  : %.2f%n", soma);
        System.out.printf("Média : %.2f%n", soma / 5);
    }

    static void exercicio9() {
        System.out.println("\n── Exercício 9: Ímpares entre 1 e 50 ──");
        for (int i = 1; i <= 50; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static void exercicio10() {
        System.out.println("\n── Exercício 10: Intervalo entre dois inteiros ──");
        System.out.print("Digite o 1º número inteiro: ");
        int a = sc.nextInt();
        System.out.print("Digite o 2º número inteiro: ");
        int b = sc.nextInt();

        int min = Math.min(a, b);
        int max = Math.max(a, b);

        System.out.println("Números no intervalo [" + min + ", " + max + "]:");
        for (int i = min; i <= max; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}