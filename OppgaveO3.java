import java.util.Scanner;

public class OppgaveO3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int n = 1;

        System.out.print("Skriv inn et tall du vil regne ut fakulteten av: ");
        n = scanner.nextInt();

        for (int i = n; i > 2; i--) {
            n *= (i-1);
        }

        System.out.println("Verdien av fakulteten blir: " + n);

        scanner.close();
    }
}
