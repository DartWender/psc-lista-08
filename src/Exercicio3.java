import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite três números: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int soma = somar(a, b, c);
        System.out.println("Soma = " + soma);
        sc.close();
    }

    static int somar(int x, int y, int z) {
        return x + y + z;
    }
}
