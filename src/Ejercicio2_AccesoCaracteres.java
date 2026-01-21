public class Ejercicio2_AccesoCaracteres {

    public static void main(String[] args) {

        String word = IOManage.readString("Dijite una palabra");

        IOManage.printMessage(" El primer carácter de la palabra es: " + word.charAt(0)
            + "\n El ultimo carácter de la palabra es: " + word.charAt(word.length()-1));
    }
    
    

    
}
