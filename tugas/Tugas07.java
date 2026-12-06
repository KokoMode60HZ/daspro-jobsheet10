import java.util.Scanner;

public class Tugas07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];
        for (int i = 0; i < 10; i++) {
            System.out.println("Input survei responden ke-" + (i + 1));
            for (int j = 0; j < 6; j++) {
                System.out.print("Pertanyaan " + (j + 1) + ": ");
                survei[i][j] = sc.nextInt();
            }
        }
        System.out.println("\n=====================================");
        System.out.println("Rata-rata tiap responden:");
        for (int i = 0; i < 10; i++) {
            double total = 0;
            for (int j = 0; j < 6; j++) {
                total = total + survei[i][j];
            }
            double rata = total / 6;
            System.out.println("Responden " + (i + 1) + ": " + rata);
        }

        System.out.println("\n=====================================");
        System.out.println("Rata-rata tiap pertanyaan:");
        for (int j = 0; j < 6; j++) {
            double total = 0;
            for (int i = 0; i < 10; i++) {
                total = total + survei[i][j];
            }
            double rata = total / 10;
            System.out.println("Pertanyaan " + (j + 1) + ": " + rata);
        }
    }
}