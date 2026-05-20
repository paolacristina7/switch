import java.util.Scanner;

public class menusistema {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("menu administrativo, escolha um numero de 1 a 5");
        int alternativa = sc.nextInt();
        switch (alternativa) {
            case 1:
                IO.println("cadastrar usuario");
                break;
            case 2:
                IO.println("listar usuarios");
                break;
            case 3:
                IO.println("atualizar usuario");
                break;
            case 4:
                IO.println("excluir usuario");
                break;
            case 5:
                IO.println("encerrar sistema");
                break;
        }
    }
}