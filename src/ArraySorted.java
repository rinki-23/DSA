import java.util.Scanner;

public class ArraySorted {
    public static boolean checkSorted(int arr[]){
        boolean isSorted = true;
        for(int i = 0; i<arr.length-1; i++){
            if(arr[i]<arr[i+1]){
              isSorted = true;
            }else{
              isSorted = false;
            }
        }
        return isSorted;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size: ");
        int size = sc.nextInt();
        System.out.println("Enter elements: ");
        int arr[] = new int[size];
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(checkSorted(arr));
    }
}
