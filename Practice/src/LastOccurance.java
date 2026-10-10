import java.util.Scanner;

public class LastOccurance {
    static void repetition(int array[], int target){
        int index = 0;

        for(int i = 0; i < array.length; i++){
            if (array[i] == target){
                index = i;
            }
        }
        System.out.println("last occurance of " + target + " is " + index);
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

        System.out.print("Enter number to find last occurance index in array:");
        int target = sc.nextInt();

        repetition(array,target);

    }
}
