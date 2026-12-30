public class ArrayOperation {
    public static void main(String[] args) {
        ArrayADTImpl arr = new ArrayADTImpl(10);
        arr.insert(10);
        arr.insert(20);
        arr.insert(30);
        arr.insert(40);
        System.out.println("Array size: " + arr.getSize());
        arr.traverse();

        arr.update(2,10);
        arr.traverse();

        int SearchIndex = arr.search(40);
        System.out.println("SearchIndex: "+ SearchIndex);

        int value = arr.get(2);
        System.out.println("Value : " + value);
        arr.delete(2);
        arr.traverse();
        System.out.println("Array Size : " + arr.getSize());
    }
}
