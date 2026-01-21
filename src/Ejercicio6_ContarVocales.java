public class Ejercicio6_ContarVocales {
    public static void main(String[] args) {
        String caracter = "";
        int count = 0;


        String frase = IOManage.readString("Digite una frase");

        frase.toLowerCase();

        for (int i = 0; i < frase.length(); i++) {
            caracter = String.valueOf(frase.charAt(i));
            if (caracter.equals("a") 
                || caracter.equals("e") 
                || caracter.equals("i") 
                || caracter.equals("o") 
                || caracter.equals("u")) {
                count++;
            }
        }

        IOManage.printMessage("El texto tiene " + count + " vocales");
    }
}
