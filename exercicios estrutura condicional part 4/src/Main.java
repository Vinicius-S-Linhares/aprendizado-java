import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x,y;


        System.out.println("digite dois numeros");
        x = sc.nextInt();
        y = sc.nextInt();

        if (x % y == 0){
            System.out.println("numero multiplos");
        }else{
            System.out.println("não são números multiplos");
        }
    }
}