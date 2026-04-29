//José Arthur Vicente Oliveira
// RA 126 194 8583


public class App {

    public static void imprimirArray(int[] num) {

        int cinco = num.length;
    
        for (int i = 0; i < cinco; i++) {
            int valor = num[i];

            System.out.println(valor);
            
        }
    }


    public static void main(String[] args) {
        int[] array = new int[5] ;

        array[0] = 10;
        array[1] = 20;
        array[2] = 30;
        array[3] = 40;
        array[4] = 50;

        imprimirArray(array);

    }
}
