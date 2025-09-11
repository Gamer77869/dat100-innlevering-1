import java.util.Scanner;
import java.lang.Math;

public class OppgaveO1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn lønnen din for å beregne trinnskatten: ");
        int bruttoinntekt = scanner.nextInt();

        double trinnskatt = 0;
        int nedreSkatteGrense;
        int øvreSkatteGrense;
        int[] skatteGrenser = {217400, 306050, 697150, 942401, 1410750};
        double[] prosentSkatt = {0.017, 0.04, 0.137, 0.167, 0.177};

        for (int i = 0; i < skatteGrenser.length; i++){

            nedreSkatteGrense = skatteGrenser[i];

            if (i != 0){
                nedreSkatteGrense += 1;
            }

            if (i == skatteGrenser.length - 1){
                if (bruttoinntekt > nedreSkatteGrense) {
                    trinnskatt += (bruttoinntekt - nedreSkatteGrense) * prosentSkatt[i];
                }
            }
            else{
                øvreSkatteGrense = skatteGrenser[i+1];

                if (bruttoinntekt > nedreSkatteGrense) {
                    trinnskatt += (Math.min(bruttoinntekt, øvreSkatteGrense) - nedreSkatteGrense) * prosentSkatt[i];
                }
            }
        }

        System.out.println("Trinnskatten du må betale blir " + (int)trinnskatt + " kroner");
        scanner.close();
    }
}