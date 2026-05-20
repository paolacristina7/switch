import java.util.Scanner;

public class conversordemeses {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Digite um numero de 1 a 12 e mostre o mes correpondente");
        int mes = sc.nextInt();
        switch (mes){
            case 1:
                IO.println("Janeiro");
                break;
            case 2:
                IO.println("fevereiro");
                break;
            case 3:
                IO.println("março");
                break;
            case 4:
                IO.println("abril");
                break;
            case 5:
                IO.println("maio");
                break;
            case 6:
                IO.println("junho");
                break;
            case 7:
                IO.println("julho");
                break;
            case 8:
                IO.println("agosto");
                break;
            case 9:
                IO.println("setembro");
                break;
            case 10:
                IO.println("outubro");
                break;
            case 11:
                IO.println("novembro");
                break;
            case 12:
                IO.println("dezembro");
                break;

        }
    }
}
