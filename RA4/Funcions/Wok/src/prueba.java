import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class prueba {
    public static Scanner sc = new Scanner(System.in);
    static String[] basesDesc = {"Fideus Cruixents", "Tallarines d'arròs",
            "Fideus d'arròs","Fins d'arròs","Arròs Gesami","Arròs Integral","Verdures Variades","Udon","croquetes"};
    static double[] basePreus = {4.10,4.10,4.10,4.10,4.10,4.10,4.10,5.10,6.5};
    static boolean[] baseMida = {true,true,true,true,true,true,true,false,false};
    static String[] salses = {"Soja", "Ostres", "Agredolça", "Teriyaki", "Picant"};
    static double[] preusIngredients = {1.50, 2.00, 1.80, 2.50, 3.00, 2.20, 1.70, 2.80, 1.60};
    static String[] ingredientsDesc = {"Pollastre", "Vedella", "Gambes", "Tofu", "Ou", "Xampinyons", "Ceba", "Pebrot", "Pastanaga"};

    public static void main(String[] args) {
        int base, mida, salsa;
        double preu ;
        ArrayList<Integer> ingre = new ArrayList<>();
        base = selectorbase();
        mida = selectormida(base);
        ingre = selectoringre();
        salsa = selectorsalsa();
        preu = calculadorpreu(base, mida, ingre);
        comanda(base, mida, ingre, salsa, preu);
    }
    public static void comanda(int base, int mida, ArrayList<Integer> ingredientes,int salsa, double preu){
        System.out.print("La teva comana es la seguent: Base de " + basesDesc[base] +", mida ");
        if (mida == 0){
            System.out.print(" normal ");
        } else if (mida == 1) {
            System.out.print(" gran ");
        }
        System.out.println("y salsa " +salses[salsa]);
        System.out.println("Los ingredientes son:");
        for (int i = 0 ; i < ingredientes.size(); i++){
            if (i == ingredientes.size()-1){
                System.out.println(salses[salsa]);

            }else {
                System.out.print(salses[salsa] + ", ");
            }
        }
        System.out.println("El preu final sera de " + preu + "€");

    }
    public static int selectorbase(){
        System.out.println("Selecciona la base del seu wok: ");
        System.out.println();
        int count =1;
        for (String h :basesDesc){
            System.out.println(count + " " + h + "  ");
            count++;
        }
        int seleccion = lector("Eliga el numero")-1;
        return seleccion;

    }
    public static int selectormida(int base){
        System.out.println("Selecciona la mida del seu wok: ");
        if (baseMida[base]){
            System.out.println("El vol gran o petit?");
            while(true){
                String mida = sc.nextLine();
                if (mida.equalsIgnoreCase("gran")){
                    return 1;
                }else if (mida.equalsIgnoreCase("petit")){
                    return 0;
                }else {
                    System.out.println("No es una mida correcta");
                    System.out.println("El vol gran o petit?");
                }
            }
        }else{
            System.out.println("Aquesta base nomes pertmet una mida.");
            return 0;
        }
    }
    public static ArrayList<Integer> selectoringre(){
        while(true){
            ArrayList<Integer> ingre = new ArrayList<>();
            System.out.println("Selecciona que ingredientes quiere añadir:");
            int count =1;
            for (String h :ingredientsDesc){
                System.out.println(count + h + "  ");
                count++;
            }
            int seleccion = lector("Eliga el numero")-1;
            ingre.add(seleccion);
            int continu = lector("Si desea añadir mas ingredientes introduzca 1, en caso contrario introduzca 0;");
            if (continu==1){
                continue;
            }else {
                return ingre;
            }
        }
    }
    public static int selectorsalsa(){
        System.out.println("Selecciona la salsa del seu wok: ");
        int count =1;
        for (String h :salses){
            System.out.println(count + h + "  ");
            count++;
        }
        int seleccion = lector("Eliga el numero")-1;
        return seleccion;
    }
    public static double calculadorpreu(int base, int mida, ArrayList<Integer> ingredients){
        double preubase= basePreus[base];
        double preuingre=0;
        if (mida == 1) preubase+=1;
        for (int n:ingredients){
            preuingre+=preusIngredients[n];
        }
        return preubase + preuingre;
    }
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
}