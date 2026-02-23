import java.util.*;
public class Base {
    public static int escollirBase(){
        int base = -1;
        System.out.println("Bases disponibles:");
        for (int i = 0; i < Main.basesDesc.length; i++) {
            System.out.printf("%2d %-20s %.2f€\n",i+1, Main.basesDesc[i], Main.basePreus[i]);
        }
        base = llegirInt("Escolleix base:",1, Main.basesDesc.length);


        return base;
    }

    public static int llegirInt(String missatge, int min, int max ){
        System.out.println(missatge);
        int base = -1;
        while (true) {
            if(Main.scan.hasNextInt()){
                base = Main.scan.nextInt();
                if(base >= min && base <= max){
                    return base;
                }
            }
            System.out.printf("Has de introduïr un nombre entre %d i %d\n", min,max);
            Main.scan.nextLine();
        }
    }
//    public static int escollirMida(){
//        int mida = -1;
//        System.out.println("Mida disponible: ");
//        for (int i = 0; i < Main.basesDesc.length; i++) {
//            System.out.printf("%2d %-20s \n",i+1, Main.basesDesc[i]);
//        }
//        mida = llegirMida("Escolleix la mida", 1, Main.baseMida.length);
//        return mida;
//    }
}
