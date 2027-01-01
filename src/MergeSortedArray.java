public class MergeSortedArray {

    public static void mergeArray(int arr[], int arr1[]){
       int size = arr.length + arr1.length;
        int arr3[] = new int[size];

        int i = 0;
        int j = 0;
        int k = 0;
        while(i < arr.length && j < arr1.length){
            if(arr[i]<arr1[j]){
                arr3[k] = arr[i];
                i++;
            }
            else{
                arr3[k] = arr1[j];
                j++;
            }
            k++;
        }
        while(i<arr.length){
            arr3[k] = arr[i];
            i++;
            k++;
        }
        while(j<arr1.length){
            arr3[k] = arr1[j];
            j++;
            k++;
        }

        for(int x = 0; x<arr3.length; x++){
            System.out.print(arr3[x] + " ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {1, 3, 5};
        int arr1[] = {2, 4, 6};
        mergeArray(arr, arr1);
    }
}
