import java.util.Scanner;

public class Utils {

    public static Scanner sc = new Scanner(System.in);


    public static int lector(String frase){
        System.out.println(frase);
        while(!sc.hasNextInt()){
            sc.nextLine();
            System.out.println("error");
            System.out.println(frase);
        }
        int num = sc.nextInt();
        sc.nextLine();
        return num;

    }
    public static int lector(String frase, int max, int min){
        int num = lector(frase);
        while(true){
            if (num > max || num < min){
                System.out.println("Error, elije un numero entre " + min + " y " + max );
                num = lector("Eliga el numero");
            }else {
                return num;
            }
        }

    }


}
