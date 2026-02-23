import java.util.ArrayList;
import java.util.Arrays;

public class Wok {

    private Base base;
    private ArrayList<Ingredients> ingredients= new ArrayList<>();
    private Salsa salsa;
    private float preu;

    private Wok(Base base, ArrayList<Ingredients> ingredients, Salsa salsa, float preu){
        this.base = base;
        this.ingredients = ingredients;
        this.salsa = salsa;
        this.preu = preu;

    }

    public static void creacioWok(){
        Base base = selectorbase();
        ArrayList<Ingredients> ingredients = selectorIngre();
        Salsa salsa = selectorsalsa();
        float preu = calculadorpreu(base,ingredients);
        Wok wok1 = new Wok(base,ingredients,salsa,preu);
        comanda(wok1);

    }
    private static void comanda(Wok wok1){
        System.out.print("La teva comana es la seguent: Base de " + wok1.base.getBase() +", mida ");
        if (wok1.base.getMida().equals("normal")){
            System.out.print(" normal ");
        } else if (wok1.base.getMida().equals("gran")) {
            System.out.print(" gran ");
        }
        System.out.println("y salsa " + wok1.salsa.getDesc());
        System.out.println("Los ingredientes son:");
        for (int i = 0 ; i < wok1.ingredients.size(); i++){
            if (i == wok1.ingredients.size()-1){
                System.out.println(wok1.ingredients.get(i).getDesc());

            }else {
                System.out.print(wok1.ingredients.get(i).getDesc() + ", ");
            }
        }
        System.out.printf("El preu final sera de %.2f€", wok1.preu);
        System.out.println();
    }



    private static float calculadorpreu(Base base, ArrayList<Ingredients> ingredients){
        float preubase = base.getPreu();
        //if (base.getMida().equals("gran")) preubase+=1;
        float preuingre = 0;
        for (Ingredients i : ingredients){
            preuingre+= i.getPreu();
        }

        return (preubase + preuingre);
    }

    private static Base selectorbase(){
        System.out.println("Selecciona la base del seu wok: ");
        System.out.println();
        int count =1;
        for (String h :Wokapp.basesDesc){
            System.out.printf("%2d %-20s %.2f€\n",count,h,Wokapp.basePreus[count-1]);
            count++;
        }
        int seleccion = Utils.lector("Eliga el numero", 9,1)-1;
        String desc = Wokapp.basesDesc[seleccion];
        float preu = (float)Wokapp.basePreus[seleccion];
        Base base1 = new Base(desc,  preu);
        System.out.println();
        System.out.println("La seva base sera " + Wokapp.basesDesc[seleccion]);
        System.out.println();
        return selectormida(base1, seleccion);
    }
    private static Base selectormida(Base base1, int base){
        System.out.println("Selecciona la mida del seu wok: ");
        if (Wokapp.baseMida[base]){
            System.out.println("El vol gran(+1€) o normal?");
            while(true){
                String mida = Utils.sc.nextLine();
                if (mida.equalsIgnoreCase("gran")){
                    System.out.println("La mida sera gran.");
                    System.out.println();
                    base1.setMida("gran");
                    break;
                }else if (mida.equalsIgnoreCase("normal")){
                    System.out.println("La mida sera normal.");
                    System.out.println();
                    base1.setMida("normal");
                    break;
                }else {
                    System.out.println("No es una mida correcta");
                    System.out.println("El vol gran o petit?");
                }
            }
        }else{
            System.out.println("Aquesta base nomes pertmet una mida.");
            System.out.println();
            base1.setMida("gran1");
        }
        return base1;
    }
    private static ArrayList<Ingredients> selectorIngre(){
        boolean z=false;
        ArrayList<Ingredients> ingre = new ArrayList<>();
        while(true){
            int count =1;
            if (!z) System.out.println("Selecciona que ingredientes quiere añadir:");
            if (z){
                System.out.println("Selecciona que ingredientes quiere añadir o introduzca 0 si no desea mas:");
            }
            z=true;

            for (String h :Wokapp.ingredientsDesc){
                System.out.printf("%2d %-20s %.2f€\n",count,h,Wokapp.preusIngredients[count-1]);
                count++;
            }
            int seleccion = Utils.lector("Eliga el numero",9,0)-1;
            if (seleccion==-1){
                System.out.println();
                return ingre;
            }
            ingre.add(new Ingredients(Wokapp.ingredientsDesc[seleccion], (float) Wokapp.preusIngredients[seleccion]));
            System.out.println();
            System.out.println(Wokapp.ingredientsDesc[seleccion] + " añadido");
            System.out.println();

        }
    }
    private static Salsa selectorsalsa(){
        System.out.println("Selecciona la salsa del seu wok: ");
        int count =1;
        for (String h :Wokapp.salses){
            System.out.println(count + " " + h + "  ");
            count++;
        }
        int seleccion = Utils.lector("Eliga el numero", 5, 1)-1;
        String desc = Wokapp.salses[seleccion];
        System.out.println();
        return new Salsa(desc);
    }




}
