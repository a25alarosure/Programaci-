import java.util.ArrayList;
import java.util.Scanner;

public class Main {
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
        base = Base.escollirBase();
//        mida = Base.escollirMida();
        // ingredients = escollirIngredients();
        // salsa = escollirSalsa();
        // preu = calcularPreu(base, mida, ingredients, salsa);
        // mostrarResumComanda(base, mida, ingredients, salsa, preu);
    }




}