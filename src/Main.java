import java.util.Scanner;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("enter an integer:");
        double integer = input.nextDouble();

        if (integer  % 5 ==0)
            System.out.println("Hifive");
        else if (integer % 2 ==0) {
            System.out.println("Hieven");
        }
    }
}