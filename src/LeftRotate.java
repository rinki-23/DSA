import java.util.Scanner;

public class LeftRotate {
    public static void leftRotate(int arr[]){
        int temp = arr[0];
        for(int i = 1; i<arr.length; i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = temp;
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void leftRotateByKPosition(int arr[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of k : ");
        int k = sc.nextInt();
        // k = k % arr.length;

        for(int j = 1; j<=k; j++){
            int temp = arr[0];

            for(int i = 1; i<arr.length; i++){
                arr[i-1] = arr[i];
            }
            arr[arr.length-1] = temp;
        }
        for(int i= 0; i<arr.length; i++){
            System.out.print(arr[i]  +" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        //leftRotate(arr);

        leftRotateByKPosition(arr);
    }
}
