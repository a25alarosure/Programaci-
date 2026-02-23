public class data {

    //Atributos estaticos
    private static String[] diesSetmana = {
            "Dilluns", "Dimarts", "Dimecres",
            "Dijous", "Divendres", "Dissabte", "Diumenge"
    };

    private static String[] mesosAny = {
            "gener", "febrer", "març", "abril", "maig", "juny",
            "juliol", "agost", "setembre", "octubre", "novembre", "desembre"
    };

    //Usable solo en objetos o instancia
    private int diaSetmana;
    private int dia;
    private int mes;
    private int any;

    data(int diaSetmana, int dia, int mes, int any){
        //Todo
    }
}
