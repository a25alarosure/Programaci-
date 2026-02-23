import java.util.ArrayList;
import java.util.Scanner;

public class llista {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int casos = sc.nextInt();
        sc.nextLine();

        int[] hores = {15, 16, 17, 18, 19, 20};
        int nivell;
        while (casos-- > 0){
            nivell = 0;
            String[] jocs = sc.nextLine().split(" ");
            int h = sc.nextInt();
            for (int i = 0; i < h; i++){
                int hora = sc.nextInt();
                for (int j = 0; j < hores.length; j++){
                    if (hores[j] == hora){
                        if(jocs[j].equals("HollowKnight") || jocs[j].equals("DarkSouls") || jocs[j].equals("Zelda") || jocs[j].equals("Eclipse")){
                            continue;
                        } else if (jocs[j].equals("LoL")){
                            nivell += 2;
                        } else {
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
