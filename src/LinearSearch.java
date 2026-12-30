import java.util.Scanner;

public class LinearSearch {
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
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == key){
                System.out.println("Index of " + key +" is "+ i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Element not found");
        }
    }
}
