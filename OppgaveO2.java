import java.util.Scanner;

public class OppgaveO2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean ugyldigPoeng = false;
        int poeng;

        for (int i = 1; i <= 10; i++) {

            do {
                if (ugyldigPoeng) {
                    System.out.print("Poengsummen du satte inn er ugyldig, vennligst skriv inn en ny poengsum for elev Nr. " + i + ": ");
                    poeng = scanner.nextInt();
                }
                else{
                    System.out.print("Skriv inn poeng summen til elev Nr. " + i + ": ");
                    poeng = scanner.nextInt();
                }

                if (poeng <= 100 && poeng >= 90) {
                    System.out.println("Elev Nr. " + i + " får en A");
                    ugyldigPoeng = false;
                } else if (poeng <= 89 && poeng >= 80) {
                    System.out.println("Elev Nr. " + i + " får en B");
                    ugyldigPoeng = false;
                } else if (poeng <= 79 && poeng >= 60) {
                    System.out.println("Elev Nr. " + i + " får en C");
                    ugyldigPoeng = false;
                } else if (poeng <= 59 && poeng >= 50) {
                    System.out.println("Elev Nr. " + i + " får en D");
                    ugyldigPoeng = false;
                } else if (poeng <= 49 && poeng >= 40) {
                    System.out.println("Elev Nr. " + i + " får en E");
                    ugyldigPoeng = false;
                } else if (poeng <= 39 && poeng >= 0) {
                    System.out.println("Elev Nr. " + i + " får en F");
                    ugyldigPoeng = false;
                } else {
                    ugyldigPoeng = true;
                }

            } while (ugyldigPoeng);
        }

        scanner.close();
    }
}