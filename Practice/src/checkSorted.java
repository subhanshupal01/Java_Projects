import java.util.Scanner;

public class checkSorted {
    static boolean isSorted(int array[]){
        boolean check = true;
        for (int i = 1; i < array.length; i++){
            if(array[i] < array[i-1]) {
                check = false;
                break;
            }
        }
        return check;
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

        System.out.println("Sorted result is " + isSorted(array));
    }
}
