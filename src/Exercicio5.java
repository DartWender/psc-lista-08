import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a taxa de imposto (%): ");
        double taxa = sc.nextDouble();
        System.out.print("Digite o custo do produto: ");
        double custo = sc.nextDouble();

        double novoValor = somaImposto(taxa, custo);
        System.out.println("Valor com imposto: R$ " + novoValor);
        sc.close();
    }

    static double somaImposto(double taxaImposto, double custo) {
        return custo + (custo * (taxaImposto / 100));
    }
}
