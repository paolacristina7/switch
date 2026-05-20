import java.util.Scanner;

public class conversaodenotas {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Digite um numero uma letra correspondente ao conceito do aluno:");
        String nota = sc.next();
        switch (nota) {
            case "a":
                IO.println("excelente");
                break;
            case "b":
                IO.println("bom");
                break;
            case "c":
                IO.println("regular");
                break;
            case "d":
                IO.println("ruim");
                break;
        }
    }
}