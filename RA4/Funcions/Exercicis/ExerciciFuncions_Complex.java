public class ExerciciFuncions_Complex {
    public static int aplica_percentatge(int donat){
        int increment = 0;
        double per = 2.1;

        increment += donat * per;

        System.out.println(increment);
        return increment;
    }
    public static int quinquenis(int a, int b){
        int quinquenis = 0;
        int pquin = b - a;

        while (pquin >= 5) {
            if (pquin % 5 == 0){
            quinquenis++;
            }
            pquin = pquin - 5;
        }
        System.out.println(quinquenis);
        return quinquenis;
    }
    public static double arrodoniment(double pi, int decimales){
        -
        return pi;
    }
    public static void main(String[] args){
        aplica_percentatge(1200);

        quinquenis(2003, 2018);

        arrodoniment(3.14159265358979, 4);
    }
}