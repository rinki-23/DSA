import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a size of array : ");
        int size = sc.nextInt();
        System.out.println("Enter elements of an array: ");
        int arr[] = new int[size];

        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter key element : ");
        int key = sc.nextInt();

        boolean found = false;
        int low =0;
        int high = arr.length-1;
        while(low<=high){
            int midIndex = (low+high)/2;
            if(arr[midIndex] == key){
                System.out.println("Element found at index "+ midIndex);
                found = true;
                break;
            }
            if(arr[midIndex]>key){
                high = midIndex-1;
            }
            if(arr[midIndex]<key){
                low = midIndex+1;
            }
        }
        if(!found){
            System.out.println("Element not found");
        }
    }
}
