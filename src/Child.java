import java.util.Objects;

public class Child {
    private String name;
    private int numCandies = 2;

    public void set(String name) {
        this.name = name;
    }

    public Child(String name) {
        this.name = name;
    }

    public void givesCandyTo(Child other) {
        this.numCandies -= 1;
        other.numCandies += 1;

        if(this.numCandies == 0) {
            System.out.println("No candies left in " + this.name);
            return;
        }
    }

    public static Child getChildByName(Child[] children, String name) {
        Child result = null;
        for(int i = 0; i < children.length; i++) {
            if(Objects.equals(children[i].name, name)) {
                result = children[i];
            }
        }

        return result;
    }
    
    public static void printChildren(Child[] children) {
        for(int i = 0; i < children.length; i++) {
            System.out.print(children[i].name + ", " + children[i].numCandies + " candies ");
        }
    }

    public String toString() {
        return this.name + ", " + this.numCandies + " candies;";
    }
    
}
