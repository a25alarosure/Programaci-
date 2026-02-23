public class EscriureDates {

    private static String[] diesSetmana = {
            "Dilluns", "Dimarts", "Dimecres",
            "Dijous", "Divendres", "Dissabte", "Diumenge"
    };

    private static String[] mesosAny = {
            "gener", "febrer", "març", "abril", "maig", "juny",
            "juliol", "agost", "setembre", "octubre", "novembre", "desembre"
    };

    public static String diaSetmana(int x) {
        if (x < 1 || x > 7) {
            return "ERROR";
        }
        return diesSetmana[x - 1];
    }

    public static String mesAny(int x) {
        if (x < 1 || x > 12) {
            return "ERROR";
        }
        return mesosAny[x - 1];
    }

    public static String escriureData(int diaSetmana, int dia, int mes, int any) {
        String nomDia = diaSetmana(diaSetmana);
        String nomMes = mesAny(mes);

        if (nomDia.equals("ERROR") || nomMes.equals("ERROR")) {
            return "ERROR";
        }

        if (nomMes.equals("abril") || nomMes.equals("agost") || nomMes.equals("octubre")) {
            return nomDia + " " + dia + " d'" + nomMes + " de " + any;
        }

        return nomDia + " " + dia + " de " + nomMes + " de " + any;
    }

    public static void main(String[] args) {
        System.out.println(escriureData(2, 11, 9, 2001));
        System.out.println("BOOM");
    }
}
