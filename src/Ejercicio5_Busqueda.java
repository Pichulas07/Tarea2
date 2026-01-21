public class Ejercicio5_Busqueda {

     public static void main(String[] args) {
        
        String frase = IOManage.readString("Dijite una frase");
        String word = IOManage.readString("Dijite una palabra dentro de la frase u otra");
    
        if (frase.contains(word)) {
            IOManage.printMessage("La palabra " + word + " SI esta contenida en la frase " + frase);
        }else{
            IOManage.printMessage("La palabra " + word + " NO esta contenida en la frase "+ frase);
        }
     }
}