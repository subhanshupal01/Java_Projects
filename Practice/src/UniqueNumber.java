import java.util.Scanner;

public class UniqueNumber {
    static int checkUnique(int array[]){
        //it mark the repeated items in array
        int n = array.length;
        for (int i = 0; i < n; i++){
            for (int j = i+1; j < n; j++){
                if (array[i] == array[j]){
                    array[i] = -1;
                    array[j] = -1;
                }
            }
        }
        //it print the remaining array
        int ans = -1;
        for (int k = 0; k < array.length; k++){
            if (array[k] > 0){
                ans = array[k];
            }
        }
        return ans;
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
        System.out.println("The unique number inside the array are: " + checkUnique(array));
    }
}
