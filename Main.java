import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite a expressão: ");
        String expressaoString = scan.nextLine();
        int tam = expressaoString.length();

        char[] expressao = expressaoString.toCharArray();
        Expressao expressao1 = new Expressao(expressao, tam);

        System.out.println("Resultado da expressão: " + expressao1.verificar());
    }
}
