
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> enciclopedia = new ArrayList<>();
        mainLoop: while (true) {

            println("Digite um letra entre a, b ou c");
            String variavel = scanner.next();

            switch (variavel) {
                case "a":
                    println("digite uma palavra a ser cadastrada");
                    String palavra = scanner.next();
                    enciclopedia.add(palavra);
                    break;

                case "b":
                    for (String p : enciclopedia) {
                        println(p);
                    }
                    break;
                case "c":
                    break mainLoop;
            }
        }
        scanner.close();
    }

    static void println(String txt) {
        System.out.println(txt);
    }

    static void print(String txt) {
        System.out.print(txt);
    }
}
