import java.net.StandardSocketOptions;
import java.util.Locale;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Locale.setDefault(Locale.US);
            Scanner sc = new Scanner(System.in);

            System.out.println("Digite um nome, um numero inteiro, e um numero decimal! ");


           String x;
           int y;
           double z;

           x = sc.next();
           y = sc.nextInt();
           z = sc.nextDouble();

            System.out.println("dados digitados:");
            System.out.println(x);
            System.out.println(y);
            System.out.println(z);




            sc.close();

    }
}