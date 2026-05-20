import java.util.Scanner;

public class calculadorasimples {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("digite o primeiro numero");
        double num1 = sc.nextInt();
        IO.println("digite segundo numero");
       double num2 = sc.nextInt();
        IO.println("digite a operação matematica ");
        String simbolo = sc.next();

        switch (simbolo) {
            case "+":
                IO.println(num1 + num2);
                break;
                case "-":
                    IO.println(num1 + num2);
                    break;
                    case "x":
                        IO.println(num1 + num2);
                        break;
                        case "/":
                            IO.println(num1 + num2);
                            break;
                    }
                }
            }