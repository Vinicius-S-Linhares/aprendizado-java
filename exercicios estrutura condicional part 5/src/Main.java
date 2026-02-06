import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float horainicio, horafinal,horasjogadas;

        System.out.println("Digite que horas o jogo começou, e que horas o jogo acabou: ");
        horainicio = sc.nextFloat();
        horafinal = sc.nextFloat();
        horasjogadas = horafinal - horainicio;

        if(horasjogadas < 0) {
            horasjogadas = (horasjogadas + 24);
            System.out.print("O JOGO DUROU " + horasjogadas + " HORAS");
        } else {
            if (horasjogadas == 0) {
                System.out.print("O JOGO DUROU 24 HORAS");
            } else {
                System.out.print("O JOGO DUROU " + horasjogadas + " HORAS");
            }


        }


    }


}
