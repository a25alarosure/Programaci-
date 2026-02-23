import java.util.ArrayList;
import java.util.Scanner;

public class Llistanegra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();
        sc.nextLine();

        int[] hores = {15, 16, 17, 18, 19, 20};

        int nivell = 0;


        for (int i = 0; i < casos; i++) {
            nivell= 0;
            String[] jocs = sc.nextLine().split(" ");
            int proba = sc.nextInt();
            for (int j = 0; j < proba; j++) {
                int hora = sc.nextInt();
                for (int k = 0; k < hores.length; k++) {
                    if (hores[k] == hora) {
                        if (jocs[k].equals("HollowKnight") || jocs[k].equals("DarkSouls") || jocs[k].equals("Zelda") || jocs[k].equals("Eclipse")) {
                            continue;
                        }else if (jocs[k].equals("LoL")) {
                            nivell+=2;
                            
                        }else {
                            nivell++;
                        }
                    }
                }
            }
            sc.nextLine();
            System.out.println("Nivell de Shitlist: " + nivell);

        }
    }
}
