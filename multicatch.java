import java.util.Scanner;

public class multicatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            
            System.out.print("enrter first number x: ");
            int x = Integer.parseInt(sc.nextLine());

            System.out.print("enter second number y: ");
            int y = Integer.parseInt(sc.nextLine());

            int z = x / y;
            System.out.println("result of division: " + z);

            int[] arr = new int[2]; 
            System.out.println("accesing the 3rd element of a 2item array...");

            int bonusValue = arr[2]; 
            System.out.println("this line will not print if an error occurs: " + bonusValue);

        } catch (ArithmeticException e) {
            System.out.println("error: cant divide by zero!!! (" + e + ")");
        } catch (NumberFormatException e) {
            System.out.println("error: enter valid integers only (" + e + ")");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("bonus aectivity error: (" + e + ")");
        } catch (Exception e) {

            System.out.println("an unexpected error occurred: " + e);
        } finally {
            sc.close();
            System.out.println("sscanner closed");
        }
    }
}