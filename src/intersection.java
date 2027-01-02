public class intersection {

    public static void intersection(int arr[], int arr1[]){
        for(int i = 0; i<arr.length; i++){
            boolean check = false;
            for(int x= 0; x<i; x++){
                if(arr[i] == arr[x]){
                    check = true;
                    break;
                }
            }
            if(check){
                continue;
            }
            for(int j = 0; j<arr1.length; j++){
                if(arr[i] == arr1[j]){
                    System.out.print(arr[i]+ " ");
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 1};
        int arr1[] = {2, 2};
        intersection(arr, arr1);
    }
}
