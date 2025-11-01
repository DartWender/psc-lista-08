import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char repetir;

        do {
            System.out.print("Digite a hora (0–23): ");
            int hora = sc.nextInt();
            System.out.print("Digite os minutos (0–59): ");
            int min = sc.nextInt();

            char periodo = converter(hora);
            int hora12 = ajustarHora(hora);
            exibirHora(hora12, min, periodo);

            System.out.print("Deseja converter outra hora? (s/n): ");
            repetir = sc.next().charAt(0);
        } while (repetir == 's' || repetir == 'S');

        sc.close();
    }

    static char converter(int hora) {
        return (hora < 12) ? 'A' : 'P';
    }

    static int ajustarHora(int hora) {
        if (hora == 0) return 12;
        else if (hora > 12) return hora - 12;
        else return hora;
    }

    static void exibirHora(int hora, int min, char periodo) {
        String periodoStr = (periodo == 'A') ? "A.M." : "P.M.";
        System.out.printf("Hora convertida: %02d:%02d %s%n", hora, min, periodoStr);
    }
}
