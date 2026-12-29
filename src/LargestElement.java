import java.util.Scanner;

public class LargestElement {
    public static void main(String[] args) {
//        int arr[] = {10, 2, 96, 78, 90};
//        int temp = arr[0];
//        for(int i = 0; i<arr.length; i++){
//            if(arr[i]>temp){
//                temp = arr[i];
//            }
//        }
//        System.out.println("Largest: " + temp);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size : ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        System.out.println("Enter elements : ");
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int temp = arr[0];
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>temp){
                temp = arr[i];
            }
        }
        System.out.println("largest : " + temp);
    }
}
