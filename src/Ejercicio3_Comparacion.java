public class Ejercicio3_Comparacion {
    public static void main(String[] args) {
        
        String word1 = IOManage.readString("Dijite un palabra");
        String word2 = IOManage.readString("Ahora la misma u otra palabra");

        if (word1.equalsIgnoreCase(word2)) {
            IOManage.printMessage("Las palabras son iguales");
        }else{
            IOManage.printMessage("Las palabras son distintas");
        }
    }
}
