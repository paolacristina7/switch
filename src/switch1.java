public class switch1 {
    static void main() {
      int dia = 12;
        switch (dia) {
            case 1:
                IO.println("hoje é domingo");
                break;
            case 2:
            IO.println("hoje é segunda");
            break;
            case 3:
            IO.println("hoje é terça");
            break;
            case 4:
                IO.println("hoje e quarta");
                break;
            case 5:
                IO.println("hoje e quinta");
            case 6:
                IO.println("hoje e sexta");
                break;
            case 7:
                IO.println("hoje e sábado");
                break;
            default:
            IO.println("digite um dia existente");

        }
    }
}

