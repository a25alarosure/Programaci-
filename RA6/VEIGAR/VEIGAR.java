package VEIGAR;
import java.util.HashMap;
import java.util.Scanner;

public class VEIGAR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int apbase = 9;
        int apcargas = 0;
        int apobj = 0;
        int manabase = 0;
        int manaobj = 0;

        boolean Rabadon = false;
        boolean bastonComprado = false;

        HashMap<String, Integer> objetos = new HashMap<>();
        objetos.put("Eco_de_Luden", 3000);
        objetos.put("Llama_Sombria", 3200);
        objetos.put("Rabadon", 3600);
        objetos.put("Impulso_Cosmico", 3100);
        objetos.put("Baston_del_Vacio", 2800);
        objetos.put("Baston_del_Arcangel", 3300);
        objetos.put("Sobrecarga_Tormentosa", 2800);

        while(true){
            int min = sc.nextInt();
            int cargas = sc.nextInt();
            int lvl = sc.nextInt();
            int oro = sc.nextInt();
            sc.nextLine();

            apcargas = apbase + cargas;
            manabase = 490 + ((lvl - 1) * 26);

            String Skill = " ";
            if (cargas > (min * 12)) Skill = "ERES UN PRO";
            else if (cargas >= (min * 9.5f)) Skill = "Bueno";
            else if (cargas >= (min * 7)) Skill = "Mejorable";
            else Skill = "ENCIENDE EL MONITOR PORFA";

            System.out.println(Skill);

            String linea = sc.nextLine();
            String[] elecciones = linea.split(",");
            for (String obj : elecciones) {
                if (objetos.containsKey(obj)) {
                    int coste = objetos.get(obj);
                    if (oro >= coste) {
                        oro -= coste;
                        objetos.remove(obj); // evitar compra doble

                        // Aplicar stats de cada objeto
                        switch (obj) {
                            case "Eco_de_Luden":
                                apobj = apobj + 100;
                                manaobj += 600;
                                manabase += manaobj;
                                break;
                            case "Llama_Sombria":
                                apobj = apobj + 110;
                                break;
                            case "Impulso_Cosmico":
                                apobj = apobj + 70;
                                break;
                            case "Baston_del_Vacio":
                                apobj = apobj + 95;
                                break;
                            case "Sobrecarga_Tormentosa":
                                apobj = apobj + 90;
                                break;
                            case "Baston_del_Arcangel":
                                apobj = apobj + 70;
                                manaobj += 600;
                                manabase += manaobj;
                                bastonComprado = true;
                                break;
                            case "Rabadon":
                                apobj = apobj + 130;
                                Rabadon = true;
                                break;
                            default:
                                break;
                        }
                    }
                }
            }

            if (bastonComprado && min >= 25) {
                manaobj += 400;
                manabase += manaobj;
                apcargas += (int)(manabase * 0.02);
            }

            if (Rabadon){
                int apF = (int) ((apcargas + apobj) * 1.3);
                System.out.println("El ap de veigar es: " + apF);
            } else {
                int apF = apcargas + apobj;
                System.out.println("El ap de veigar es: " + apF);
            }

            if (min >= 40) break;
        }
    }
}