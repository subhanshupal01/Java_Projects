import java.util.Scanner;
public class TargetSum {
    static int TripletSum(int array[],int target){
        int ans = 0;
        for (int i = 0; i < array.length; i++){
            for (int j = i+1; j < array.length; j++){
                for (int k = j+1; k < array.length; k++){
                    if (array[i] + array[j] + array[k] == target) {
                        ans++;
                    }
                }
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

        System.out.print("Enter target to get number of pair:");
        int target = sc.nextInt();

        System.out.println("The number of pair add to hit target: " + TripletSum(array, target));
    }
}
