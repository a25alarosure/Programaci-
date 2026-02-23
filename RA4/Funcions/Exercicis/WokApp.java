import java.util.ArrayList;
import java.util.Scanner;

public class WokApp {
    static Scanner scan = new Scanner(System.in);
    static String[] basesDesc = {"Fideus Cruixents", "Tallarines d'arròs",
            "Fideus d'arròs","Fins d'arròs","Arròs Gesami","Arròs Integral","Verdures Variades","Udon"};
    static double[] basePreus = {4.10,4.10,4.10,4.10,4.10,4.10,4.10,5.10};
    static boolean[] baseMida = {true,true,true,true,true,true,true,false};
    static String[] salses = {"Soja", "Ostres", "Agredolça", "Teriyaki", "Picant"};
    static double[] preusIngredients = {1.50, 2.00, 1.80, 2.50, 3.00, 2.20, 1.70, 2.80, 1.60};
    static String[] ingredientsDesc = {"Pollastre", "Vedella", "Gambes", "Tofu", "Ou", "Xampinyons", "Ceba", "Pebrot", "Pastanaga"};

    public static void main(String[] args) {
        int base, mida, salsa;
        double preu;
        ArrayList<Integer> ingredients;
        base = escollirBase();
        mida = escollirMida();
        // ingredients = escollirIngredients();
        // salsa = escollirSalsa();
        // preu = calcularPreu(base, mida, ingredients, salsa);
        // mostrarResumComanda(base, mida, ingredients, salsa, preu);
    }
    
    public static int escollirBase(){
        int base = -1;
        System.out.println("Bases disponibles:");
        for (int i = 0; i < basesDesc.length; i++) {
            System.out.printf("%2d %-20s %.2f€\n",i+1,basesDesc[i],basePreus[i]);
        }
        base = llegirInt("Escolleix baase:",1,basesDesc.length);


        return base;
    }

    public static int llegirInt(String missatge, int min, int max ){
        System.out.println(missatge);
        int base = -1;
        while (true) {
            if(scan.hasNextInt()){
                base = scan.nextInt();
                if(base >= min && base <= max){
                    return base;
                }
            }
            System.out.printf("Has de introduïr un nombre entre %d i %d\n", min,max);
            scan.nextLine();
        }
    } 

    public static int escollirMida(){
        int mida = -1;
        System.out.println("Mida disponible: ");
        for (int i = 0; i < basesDesc.length; i++) {
            System.out.printf("%2d %-20s \n",i+1,basesDesc[i]);
        }
        mida = llegirMida("Escolleix la mida", 1, baseMida.length);
        return mida;
    }
    public static int llegirMida(String msg, int min, int max){

        return 
    }
}