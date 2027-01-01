public class countEvenOrOdd {

    public static void evenOrOddChecker(int arr[]){
        int even = 0;
        int odd = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]%2 == 0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Even : " + even);
        System.out.println("Odd :" + odd);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3, 4, 5};
        evenOrOddChecker(arr);
    }
}
