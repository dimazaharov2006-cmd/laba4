package Laba4;
import java.util.Random;
public class Example5 {
    public static void main(String[] args) {

        Random random = new Random();

        int str = 5;
        int stb = 3;

        int[][] numbers = new int[str][stb];

        System.out.println("Исходный массив: ");

        for (int i = 0; i < str; i++){
            for (int j = 0; j < stb; j++){
                numbers[i][j] = random.nextInt(10);
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
        int[][] newnumbers = new int[stb][str];

        for (int i = 0; i < stb; i++){
            for (int j = 0; j < str; j++) {
                newnumbers[i][j] = numbers[j][i];
            }
        }
        System.out.println("Новый массив: ");

        for (int i = 0; i < stb; i++){
            for (int j = 0; j < str; j++){
                System.out.print(newnumbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}
