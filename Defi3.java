
import java.util.Random;

public class Defi3 {
}

void main() {


    Random rd=new Random();
    int intervalDeviner = (int)(Math.random()*100)+1;

    Scanner scanner =new Scanner(System.in);
    System.out.println("donnez un numero");
    int dvn= scanner.nextInt();

    System.out.println("Choix un numero ");
    while (dvn!=intervalDeviner){
        if (dvn > intervalDeviner) {
            System.out.println("le numero est grand.");
        }
     else if (dvn<intervalDeviner){
            System.out.println("le numero est petit.");
            }
        System.out.println("donnez un numero");
        dvn= scanner.nextInt();
    }
    if (dvn==intervalDeviner){
        System.out.println("t'as trouvé ! Bravo");

    }
    }






