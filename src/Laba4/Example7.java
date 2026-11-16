package Laba4;

public class Example7 {
    public static void main(String[] args) {

        int str = 5;
        int stb = 6;

        int[][] numbers = new int[str][stb];
        int n = 1;

        for (int i = 0; i < str; i++){

            if(i % 2 == 0) {
                for (int j = 0; j < stb; j++) {
                    numbers[i][j] = n;
                    n++;
                }
            }else {
                for (int j = stb - 1; j >= 0; j--){
                    numbers[i][j] = n;
                    n++;
                }
            }
        }
        System.out.println("Массив змейкой:");

        for (int i = 0; i < str; i++){
            for (int j = 0; j < stb; j++){
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}
