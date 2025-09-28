import java.util.Scanner;
public class example{
    static String get_name(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is your name: ");
        String n = keyboard.nextLine();
        return n;
    }
    public static void main(String[] args){
        System.out.println("Welcome to the Java Greeter!");
        String name = get_name();
        System.out.println("Hello, "+name+"!");
    }
}
/*
Outputs:
Welcome to the Java Greeter!
What is your name: Alex
Hello, Alex!
*/