public class Ejercicio8_ValidacionContrasena {

    private static String MAYUS = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
    public static void main(String[] args) {
        String password = IOManage.readString("Digite una contraseña la cual sea de al menos 8 caráteres y que posea al menos una mayúscula");

        if (password.length() >= 8 && validatorMayus(password)) {
            IOManage.printMessage("Contraseña valida");
        }else{
            IOManage.printMessage("Contraseña invalida");
        }
        
    }

    private static boolean validatorMayus(String password){
        for (int i = 0; i < MAYUS.length(); i++) {
            if (password.contains(String.valueOf(MAYUS.charAt(i)))) {
                return true;
            }
        }
        return false;
    }
}
