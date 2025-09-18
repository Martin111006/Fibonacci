import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        int total = 18;
        ArrayList<Integer> serie = new ArrayList<>();
        serie.add(0);
        serie.add(1);
        for (int j = 2; j < total; j++) {
            int valor = serie.get(j - 1) + serie.get(j - 2);
            serie.add(valor);
        }
        System.out.println("Serie Fibonacci de " + total + " números:");
        System.out.println(serie);
        System.out.println("El valor en el índice 5 es: " + serie.get(5));
    }
}
