import java.util.Scanner;

public class niveldeacesso {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("escolha entre A F e C para um tipo");
       String codigo = sc.next();
       switch (codigo) {
           case "A":
               IO.println("acesso liberado");
               break;
           case "F":
               IO.println("acesso de funcionarios");
               break;
           case "C":
               IO.println("acesso de clientes");
               break;
       }


    }

}
