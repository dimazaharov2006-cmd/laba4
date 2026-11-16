package Laba4;

public class Example2 {
    public static void main(String[] args) {
       int i;
       int j;
       int z;
       int figure = 10;


       for (i = 0; i <= figure; i++){
           System.out.print("Номер строки " + " ");
           z = 0;

           for (j = 0; j < figure - i; j++){
               System.out.print("+");
               z++;
           }
           System.out.println(" Количество символов в строке " + z);
       }
    }
}
