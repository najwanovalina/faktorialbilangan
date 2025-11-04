import java.util.Scanner;

public class faktorial {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan bilangan bulat positifnya:");
        int n = in.nextInt();

        if (n < 0) {
            System.out.println("Harus memasukkan bilangan bulat yang positif:");
        } else {
            int faktorial = 1;
            for (int i = 1; i < n; i++) {
                faktorial = faktorial * i;

                System.out.println("Hasil faktorial dari " + n + faktorial);

            }
        }
    }

}
