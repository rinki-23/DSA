public class secondSmallest {

    public static void minElement(int arr[]){
        int min = arr[0];
        int min1 = arr[1];

        // check smallest
        for(int i = 0; i<arr.length; i++){
            if(min>arr[i]){
                min1 = min;
                min = arr[i];
            }
            // check second smallest
            else if(min1>arr[i] && arr[i] != min){
                min1 = arr[i];
            }

        }
        System.out.println("Second smallest : " + min1);
    }
    public static void main(String[] args) {
        int arr[] = {10, 20, 15};
        minElement(arr);
    }
}
