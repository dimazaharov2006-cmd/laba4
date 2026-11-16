package Laba4;

public class Example4 {
    public static void main(String[] args) {

        int str = 10;
        int stb = 10;

        int numbers[][] = new int[str][stb];

        for (int i = 0; i < str; i++){
            for (int j = 0; j < stb; j++){
                numbers[i][j] = 7;
            }
        }

                for (int i = 0; i < str; i++){
                    for (int j = 0; j < i; j++){
                        System.out.print(numbers[i][j] + " ");
            }
                    System.out.println();
        }

    }
}
