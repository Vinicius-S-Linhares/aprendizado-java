import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc= new Scanner(System.in);

        String nome,sobrenome,cursoAtual,DescricaoPessoal; // para definir minha string

        System.out.println("digite seu nome: ");
        nome = sc.nextLine();

        System.out.println("Digite seu sobrenome:");
        sobrenome = sc.nextLine();

        System.out.println("digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("digite sua altura:");
        double altura = sc.nextDouble();

        System.out.println("digite seu sexo(m/f) :" );
        char sexo = sc.next().charAt(0);

        sc.nextLine();
        System.out.println("digite seu curso atual: ");
        cursoAtual = sc.nextLine();


        System.out.println("escreva uma breve descrição pessoal:");
        DescricaoPessoal = sc.nextLine();

        System.out.println("\n--- RESUMO ---");
        System.out.println("Nome: " + nome);
        System.out.println("Sobrenome:" + sobrenome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Sexo: " + sexo);
        System.out.println("Curso Atual: " + cursoAtual);
        System.out.println("Descrição: " + DescricaoPessoal);


        sc.close();


    }
}