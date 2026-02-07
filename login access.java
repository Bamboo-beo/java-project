import java.util.Scanner;
public class method1 {

    public static void main(String[] args){

         String user [] = {"Jimwell", "Bamboo", "Curry","kalo", "beo" };

        Scanner Object = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = Object.nextLine();

        boolean access = false;

        for(String users: user){
            if(users.equalsIgnoreCase(name)){
                access = true;
                break;
            }
        }

        if(access){
            System.out.println("access granted");
        }
        else{
            System.out.println("acces denied");
        }


    }
}