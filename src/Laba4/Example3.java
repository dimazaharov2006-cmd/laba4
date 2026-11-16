package Laba4;

public class Example3 {
    public static void main(String[] args) {

        int str = 5;
        int stb = 10;

        int [][] numbers = new int[str][stb];

        for (int i = 0; i < str; i++){
            for (int j = 0; j < stb; j++){
                numbers[i][j] = 2;
            }
        }
        for (int i = 0; i < str; i++){
            for (int j = 0; j < stb; j++){
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}
