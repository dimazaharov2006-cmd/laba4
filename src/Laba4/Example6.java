package Laba4;

import java.util.Random;
public class Example6 {
    public static void main(String[] args) {

        Random random = new Random();

        int str = 5;
        int stb = 5;

        int[][] numbers = new int[str][stb];

        System.out.println("Исходный массив: ");

        for (int i = 0; i < str; i++) {
            for (int j = 0; j < stb; j++) {
                numbers[i][j] = random.nextInt(10);
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        int deleteStr = random.nextInt(str);
        int deleteStb = random.nextInt(stb);

        System.out.println("Удаляем строку " + deleteStr);
        System.out.println("Удаляем столбец " + deleteStb);

        int[][] newnumbers = new int[str - 1][stb - 1];

        int I = 0;

        for (int i = 0; i < str; i++) {
            if (i == deleteStr) {
                continue;
            }

            int J = 0;

            for (int j = 0; j < stb; j++) {
                if (j == deleteStb) {
                    continue;

                }
                newnumbers[I][J] = numbers[i][j];
                J++;
            }
            I++;
        }
        System.out.println("Новый массив: ");

        for (int i = 0; i < str - 1; i++){
            for (int j = 0; j < stb - 1;j++){
                System.out.print(newnumbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}