public class Ejercicio4_Conversion {
     
    public static void main(String[] args) {
        
        String frase = IOManage.readString("Dijite una frase");

        IOManage.printMessage("La frase original es: " + frase
        + "\nMayúsculas: " + frase.toUpperCase()
        + "\nMinúsculas: " + frase.toLowerCase());
    }
    
}