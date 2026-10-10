import java.util.Scanner;

public class Occurance {

    static void repeatition(int array[], int target){
        int count = 0;
        for(int i = 0; i < array.length; i++){
            if (array[i] == target){
                count++;
            }
        }
        System.out.println("number of " + target + " repeat is " + count);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter the number of items in array: ");
        int n = sc.nextInt();

        int array[] = new int[n];

        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        System.out.print("Enter number to find in array:");
        int target = sc.nextInt();

        repeatition(array,target);

    }
}
