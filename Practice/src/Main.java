import java.util.Scanner;

public class Main{
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of items in array: ");
        int n = sc.nextInt();

        int array[] = new int[n];
//        taking array input
        System.out.print("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

//        output of array
        System.out.print("Array elements are: ");
        for(int j = 0; j < n; j++){
            System.out.print(array[j] + " ");
        }

    }
}