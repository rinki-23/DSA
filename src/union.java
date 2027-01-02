public class union {
    public static void union(int arr[], int arr1[]){
        for(int i = 0; i<arr.length; i++){
            boolean check = false;
            for(int x= 0; x<i; x++){
                if(arr[i] == arr[x]){
                    check = true;
                    break;
                }
            }
            if(!check){
                System.out.print(arr[i] + " ");
            }
        }

        for(int i = 0; i<arr1.length; i++){
            boolean check = false;
            for(int j = 0; j<arr.length; j++){
                if(arr1[i] == arr[j]){
                    check = true;
                    break;
                }
            }
            for(int x = 0; x<i; x++){
                if(arr1[i] == arr1[x]){
                    check = true;
                    break;
                }
            }
            if(!check){
                System.out.print(arr1[i] + " ");
            }
        }
        }

    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 1};
        int arr1[] = {2, 3};
        union(arr, arr1);
    }
}
