import java.util.Scanner;

public class verificaçaodevogais {
    static void main() {
        IO.println("fale uma letra entre A E I O U");
        Scanner sc = new Scanner(System.in);
        String letra = sc.next();
        switch (letra) {
            case "A","a":
                IO.println("e uma vogal");
                break;
            case "E","e":
                IO.println("e uma vogal");
                break;
            case "I", "i":
                IO.println("e uma vogal");
                break;
            case "O","o":
                IO.println("e uma vogal");
                break;
            case "U","u":
                IO.println("e uma vogal");
                break;
            default:
                IO.println("nao e uma vogal");
        }
    }
}