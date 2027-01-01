public class smallestElement {

    public static void findMinElement(int arr[]){
        int min = arr[0];
        for(int i = 0; i<arr.length; i++){
            if(min>arr[i]){
                min = arr[i];
            }
        }
        System.out.println("Minimum Element: " + min);
    }

    public static void main(String[] args) {
        int arr[] = {4, 2, 7, 1, 9};
        findMinElement(arr);
    }
}
