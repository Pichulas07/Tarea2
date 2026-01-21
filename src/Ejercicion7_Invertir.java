public class Ejercicion7_Invertir {
    public static void main(String[] args) {

        String word = IOManage.readString("Digite una palabra");
        String wordInvert = "";
        

        for (int i = word.length() -1; i >= 0; i--) {
            wordInvert += word.charAt(i);
        }

        IOManage.printMessage("Palabra invertida: " + wordInvert);
    }
}
