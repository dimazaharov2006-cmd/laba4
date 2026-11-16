package Laba4;

public class Primer2 {
    public static String getPrimer2String(String encryptString, int shift){
        char[] arrayChar = encryptString.toCharArray();

        long[] arrayInt = new long[arrayChar.length];

        char[] arrayCharNew = new char[arrayChar.length];

        for (int i = 0; i < arrayChar.length; i++){

            arrayInt[i] = arrayChar[i] + shift;

            arrayCharNew[i] = (char) arrayInt[i];
        }
        encryptString = new String(arrayCharNew);

        return encryptString;

    }
}
