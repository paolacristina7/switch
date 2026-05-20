import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;

public class cardapiolanchonete {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Qual lanche voce vai querer");
        int lanche = sc.nextInt();
        switch (lanche) {
            case 1:
                IO.println("Xburguer  15,00");
                break;
            case 2:
                IO.println("Xsalada 18,00");
                break;
            case 3:
                IO.println("refri 7,00");
                break;
            case 4:
                IO.println("batata frita 12,00");
                break;
            default:
                IO.println("digite um numero para o pedido");

        }
    }}
