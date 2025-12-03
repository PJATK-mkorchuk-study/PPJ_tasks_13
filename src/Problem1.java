import java.util.Objects;
import java.util.Scanner;

public class Problem1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Child[] children = new Child[3];

        for(int i = 0; i < children.length; i++) {
            String name = "";
            System.out.print("Enter children's names: ");
            name = sc.nextLine();
            Child c = new Child(name);
            children[i] = c;
        }

        System.out.println(children.length + " children: " + children[0].toString()   + " " + children[1].toString() + " " + children[2].toString());

        while(true) {

            System.out.print("Enter two names(giver and retriever): ");
            String name1 = sc.nextLine();
            String name2 = sc.nextLine();
            if(Objects.equals(name1, "q") || Objects.equals(name2, "q")) {
                break;
            }
            Child giver = Child.getChildByName(children, name1);
            Child retriever = Child.getChildByName(children, name2);

            if(giver == null) {
                System.out.println("Invalid giver");
               break;
            }

            if(retriever == null) {
                System.out.println("Invalid retriever");
                break;
            }

            giver.givesCandyTo(retriever);
            System.out.println(children[0].toString() + " " + children[1].toString() + " " + children[2].toString() + " ");

        }
    }
}
