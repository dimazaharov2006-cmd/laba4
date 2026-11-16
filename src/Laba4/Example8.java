package Laba4;
import java.util.Scanner;
public class Example8 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования: ");
        String n = in.nextLine();

        System.out.println("Введите ключ: ");
        int k = in.nextInt();

        char[] mas = n.toCharArray();

        for (int i = 0; i < mas.length; i++){
            mas[i] = (char) (mas[i] + k);
        }
        String encrypted = new String(mas);

        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n): ");
        String a = in.next();
        if (a.equalsIgnoreCase("y")){
            for (int i = 0; i < mas.length; i++){
                mas[i] = (char) (mas[i] - k);
            }
            String decrypted = new String(mas);
            System.out.println("Текст после обратного преобразования: " + decrypted);
        }
        else if (a.equalsIgnoreCase("n")){
            System.out.println("До свидания!");
        }
        else {
            System.out.println("Введите корректный ответ");
        }
        in.close();
    }
}
