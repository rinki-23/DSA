public class SecondLargest {
    public static void main(String[] args) {
        int arr[] = {78, 90, 99, 123, 76, 89};
        int max = arr[0];
        int max1 = arr[1];
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>max){
                max1 = max;
                max = arr[i];
            } else if (arr[i]>max1 && arr[i]!=max) {
                max1 = arr[i];
            }
        }
        System.out.println("Second largest: " +max1);
    }
}
