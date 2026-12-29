public class CountOccurrence {
    public static void main(String[] args) {
        int arr[] = {90, 80, 78, 80, 76, 56, 80};
        int targetElement = 80;
        int count = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == targetElement){
                count++;
            }
        }
        System.out.println("Count : " + count);
    }
}
