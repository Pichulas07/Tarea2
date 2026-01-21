import java.util.Scanner;

public class IOManage {
    
    private static Scanner sc = new Scanner(System.in);

    public static String readString(String m){
        System.out.println(m);
        return sc.nextLine();
    }

    public static void printMessage(String m){
        System.out.println(m);
    }
}
