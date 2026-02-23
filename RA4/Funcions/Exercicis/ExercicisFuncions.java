import java.util.ArrayList;

public class ExercicisFuncions {
    //Ex1
    public static void saludar(){
        System.out.println("Hola, món!");
    }
    //Ex2
    public static int suma(int a, int b){
        int suma = a + b;
        return suma;
    }
    //Ex3
    public static int esParell(int n){
        int parell = n % 2;
        if (parell == 0){
            System.out.println("True");
        } else  {
            System.out.println("False");
        }
        return parell;
    }
    //Ex4
    public static int maxim(int a, int b){
        int max = Math.max(a, b);
        System.out.println(max);
        return max;
    }
    //Ex5
    public static int comptaVocals(String text){
        int contador = 0;
        for (int i = 0; i < text.length(); i++){
            char c = text.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                contador++;
            }
        }
        System.out.println("Número de vocales: " + contador);
        return contador;
    }
    //Ex6
    public static int Factorial(int n){
        int r = 1;
        for (int i = 1; i <= n; i++){
            r = r * i;
        }
        System.out.println(r);
        return n;
    }
    //Ex7
    public static int sumaArray(int[] nums){
        int suma = 0;
        for (int i = 0; i < nums.length; i++){
             suma += nums[i];
        }
        System.out.println("La suma del array és: " + suma);
        return suma; 
    }
    //Ex8
    public static String iverteix(String text){
        String invertido = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            invertido = invertido + text.charAt(i);
        }

        System.out.println(invertido);
        return invertido;
    }
    //Ex9
    
    //Ex10
    public static int[] eliminaDuplicats(int[] nums){
        ArrayList<Integer> lista = new ArrayList<>();

        for (int v : nums) {
            if (!lista.contains(v)) {
                lista.add(v);
            }
        }

        int[] nuevoArray = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            nuevoArray[i] = lista.get(i);
        }

        return nuevoArray;
    }
    public static void main(String[] args) {
        //Ex1
        saludar();
        //Ex2
        System.out.println("La suma és. " + suma(2, 5));
        //Ex3
        esParell(4);
        //Ex4
        maxim(3, 5);
        //Ex5
        comptaVocals("Juan");
        //Ex6
        Factorial(5);
        //Ex7
        int[] nums = {1, 2, 3, 4, 5};
        System.out.println(sumaArray(nums));
        //Ex8
        iverteix("Juan");
        //Ex9

        //Ex10
        int[] array = {1, 2, 3, 2, 4, 1, 5};
        int[] resultado = eliminaDuplicats(array);

        for (int v : resultado) {
            System.out.print(v + " ");
        }
        System.out.println();
    }
}